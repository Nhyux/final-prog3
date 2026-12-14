package unlar.edu.ar.final_prog3.repository;

import org.springframework.stereotype.Repository;
import unlar.edu.ar.final_prog3.model.Socio;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class SocioRepository {
    private final Map<Integer, Socio> socios = new HashMap<>();

    public void guardar(Socio socio) {
        socios.put(socio.getId(), socio);
    }

    public Optional<Socio> buscarPorId(int id) {
        return Optional.ofNullable(socios.get(id));
    }
}