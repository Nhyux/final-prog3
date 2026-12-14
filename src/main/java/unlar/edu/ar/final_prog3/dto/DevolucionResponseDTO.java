package unlar.edu.ar.final_prog3.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DevolucionResponseDTO {
    private String mensaje;
    private String codigoMaterial;
    private String tituloMaterial;
    private String nombreSocio;
    private String tipoSocio;
    private String estrategiaAplicada;
    private int diasAtraso;
    private double multaBase;
    private double multaFinal;
}