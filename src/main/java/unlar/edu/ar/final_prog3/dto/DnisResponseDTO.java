package unlar.edu.ar.final_prog3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Set;

@Data
@AllArgsConstructor
public class DnisResponseDTO {
    private int cantidadOriginal;
    private int cantidadUnicos;
    private Set<String> dnisUnicos;
}