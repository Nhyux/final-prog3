package unlar.edu.ar.final_prog3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MaterialResponseDTO {
    private String codigo;
    private String titulo;
    private String tipo;
    private String detalle;
    private boolean disponible;
}