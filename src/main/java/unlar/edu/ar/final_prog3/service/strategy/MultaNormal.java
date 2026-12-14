package unlar.edu.ar.final_prog3.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class MultaNormal implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        return diasAtraso * 100.0;
    }
}