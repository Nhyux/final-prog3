package unlar.edu.ar.final_prog3.repository;

import org.springframework.stereotype.Repository;
import unlar.edu.ar.final_prog3.model.Material;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class MaterialRepository {
    private final Map<String, Material> materiales = new HashMap<>();

    public void guardar(Material material) {
        materiales.put(material.getCodigo(), material);
    }

    public Optional<Material> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(materiales.get(codigo));
    }

    public List<Material> listarTodos() {
        return new ArrayList<>(materiales.values());
    }
}