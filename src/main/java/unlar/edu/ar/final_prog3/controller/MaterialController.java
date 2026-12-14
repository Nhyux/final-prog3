package unlar.edu.ar.final_prog3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import unlar.edu.ar.final_prog3.dto.MaterialResponseDTO;
import unlar.edu.ar.final_prog3.service.PrestamoService;

import java.util.List;

@RestController
@RequestMapping("/api/materiales")
@RequiredArgsConstructor
public class MaterialController {

    private final PrestamoService prestamoService;

    @GetMapping("/disponibles")
    public ResponseEntity<List<MaterialResponseDTO>> obtenerDisponibles() {
        return ResponseEntity.ok(prestamoService.listarDisponibles());
    }
}