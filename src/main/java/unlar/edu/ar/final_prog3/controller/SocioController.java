package unlar.edu.ar.final_prog3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_prog3.dto.DnisRequestDTO;
import unlar.edu.ar.final_prog3.dto.DnisResponseDTO;
import unlar.edu.ar.final_prog3.service.PrestamoService;

@RestController
@RequestMapping("/api/socios")
@RequiredArgsConstructor
public class SocioController {

    private final PrestamoService prestamoService;

    @PostMapping("/depurar-duplicados")
    public ResponseEntity<DnisResponseDTO> depurarDuplicados(@Valid @RequestBody DnisRequestDTO request) {
        return ResponseEntity.ok(prestamoService.depurarDnisDuplicados(request));
    }
}