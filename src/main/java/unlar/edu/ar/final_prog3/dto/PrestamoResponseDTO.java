package unlar.edu.ar.final_prog3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PrestamoResponseDTO {
    private String mensaje;
    private String codigoMaterial;
    private String tituloMaterial;
    private String nombreSocio;
    private boolean disponible;
}