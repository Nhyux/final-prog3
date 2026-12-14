package unlar.edu.ar.final_prog3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_prog3.dto.*;
import unlar.edu.ar.final_prog3.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;

    @PostMapping("/prestar")
    public ResponseEntity<PrestamoResponseDTO> prestar(@Valid @RequestBody PrestarRequestDTO request) {
        return ResponseEntity.ok(prestamoService.prestar(request));
    }

    @PostMapping("/devolver")
    public ResponseEntity<DevolucionResponseDTO> devolver(@Valid @RequestBody DevolucionRequestDTO request) {
        return ResponseEntity.ok(prestamoService.devolver(request));
    }
}