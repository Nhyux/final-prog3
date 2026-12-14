package unlar.edu.ar.final_prog3.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import unlar.edu.ar.final_prog3.dto.*;
import unlar.edu.ar.final_prog3.exception.BusinessRuleException;
import unlar.edu.ar.final_prog3.exception.ResourceNotFoundException;
import unlar.edu.ar.final_prog3.model.*;
import unlar.edu.ar.final_prog3.repository.MaterialRepository;
import unlar.edu.ar.final_prog3.repository.SocioRepository;
import unlar.edu.ar.final_prog3.service.strategy.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;
    private final MultaNormal multaNormal;
    private final MultaCampania multaCampania;
    private final MultaFinDeSemana multaFinDeSemana;

    public PrestamoResponseDTO prestar(PrestarRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new ResourceNotFoundException("Material no encontrado: " + request.getCodigoMaterial()));

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado con ID: " + request.getSocioId()));

        if (!material.isDisponible()) {
            throw new BusinessRuleException("El material '" + material.getTitulo() + "' ya se encuentra prestado.");
        }

        material.setDisponible(false);
        materialRepository.guardar(material);

        return new PrestamoResponseDTO(
                "Préstamo registrado exitosamente",
                material.getCodigo(),
                material.getTitulo(),
                socio.getNombre(),
                material.isDisponible()
        );
    }

    public DevolucionResponseDTO devolver(DevolucionRequestDTO request) {
        Material material = materialRepository.buscarPorCodigo(request.getCodigoMaterial())
                .orElseThrow(() -> new ResourceNotFoundException("Material no encontrado: " + request.getCodigoMaterial()));

        Socio socio = socioRepository.buscarPorId(request.getSocioId())
                .orElseThrow(() -> new ResourceNotFoundException("Socio no encontrado con ID: " + request.getSocioId()));

        if (material.isDisponible()) {
            throw new BusinessRuleException("El material '" + material.getTitulo() + "' ya estaba disponible en biblioteca.");
        }

        MultaStrategy strategy = resolverEstrategia(request.getTipoEstrategia());
        double multaBase = strategy.calcular(request.getDiasAtraso());
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        materialRepository.guardar(material);

        String nombreEstrategia = (request.getTipoEstrategia() == null || request.getTipoEstrategia().isBlank())
                ? "NORMAL"
                : request.getTipoEstrategia().toUpperCase();

        return new DevolucionResponseDTO(
                "Devolución registrada exitosamente",
                material.getCodigo(),
                material.getTitulo(),
                socio.getNombre(),
                socio.getClass().getSimpleName(),
                nombreEstrategia,
                request.getDiasAtraso(),
                multaBase,
                multaFinal
        );
    }

    public List<MaterialResponseDTO> listarDisponibles() {
        return materialRepository.listarTodos().stream()
                .filter(Material::isDisponible)
                .map(this::mapearMaterialADTO)
                .collect(Collectors.toList());
    }

    public DnisResponseDTO depurarDnisDuplicados(DnisRequestDTO request) {
        List<String> listaOriginal = request.getDnis();
        Set<String> unicos = new HashSet<>(listaOriginal);
        return new DnisResponseDTO(listaOriginal.size(), unicos.size(), unicos);
    }

    private MultaStrategy resolverEstrategia(String tipo) {
        if (tipo == null || tipo.isBlank() || tipo.equalsIgnoreCase("NORMAL")) {
            return multaNormal;
        }
        return switch (tipo.toUpperCase()) {
            case "CAMPANIA" -> multaCampania;
            case "FIN_DE_SEMANA" -> multaFinDeSemana;
            default -> throw new BusinessRuleException("Estrategia inválida: " + tipo + ". Valores permitidos: NORMAL, CAMPANIA, FIN_DE_SEMANA");
        };
    }

    private MaterialResponseDTO mapearMaterialADTO(Material m) {
        if (m instanceof Libro libro) {
            return new MaterialResponseDTO(libro.getCodigo(), libro.getTitulo(), "Libro", "Autor: " + libro.getAutor(), libro.isDisponible());
        } else if (m instanceof Revista revista) {
            return new MaterialResponseDTO(revista.getCodigo(), revista.getTitulo(), "Revista", "Edición N° " + revista.getNumeroEdicion(), revista.isDisponible());
        }
        return new MaterialResponseDTO(m.getCodigo(), m.getTitulo(), "Material", "-", m.isDisponible());
    }
}
