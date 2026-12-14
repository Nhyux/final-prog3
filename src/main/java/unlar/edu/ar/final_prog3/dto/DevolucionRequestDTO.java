package unlar.edu.ar.final_prog3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DevolucionRequestDTO {
    @NotBlank(message = "El código del material es obligatorio")
    private String codigoMaterial;

    @NotNull(message = "El ID del socio es obligatorio")
    private Integer socioId;

    @Min(value = 0, message = "Los días de atraso no pueden ser negativos")
    private int diasAtraso;

    private String tipoEstrategia; // NORMAL, CAMPANIA, FIN_DE_SEMANA
}