package unlar.edu.ar.final_prog3.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class DnisRequestDTO {
    @NotEmpty(message = "La lista de DNIs no puede estar vacía")
    private List<String> dnis;
}
