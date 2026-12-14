package unlar.edu.ar.final_prog3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrestarRequestDTO {
    @NotBlank(message = "El código del material es obligatorio")
    private String codigoMaterial;

    @NotNull(message = "El ID del socio es obligatorio")
    private Integer socioId;
}