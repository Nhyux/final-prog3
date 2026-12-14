package unlar.edu.ar.final_prog3.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import unlar.edu.ar.final_prog3.model.*;
import unlar.edu.ar.final_prog3.repository.MaterialRepository;
import unlar.edu.ar.final_prog3.repository.SocioRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;

    @Override
    public void run(String... args) {
        materialRepository.guardar(new Libro("LIB-001", "Clean Code", true, "Robert C. Martin"));
        materialRepository.guardar(new Libro("LIB-002", "Design Patterns", true, "Erich Gamma"));
        materialRepository.guardar(new Revista("REV-001", "National Geographic", true, 245));
        materialRepository.guardar(new Revista("REV-002", "IEEE Software", true, 41));

        socioRepository.guardar(new SocioRegular(1, "Juan Pérez"));
        socioRepository.guardar(new SocioPremium(2, "María Gómez"));
    }
}