package co.edu.uniquindio.poo.gamestore.service;

import co.edu.uniquindio.poo.gamestore.exception.ResourceNotFoundException;
import co.edu.uniquindio.poo.gamestore.model.Desarrolladora;
import co.edu.uniquindio.poo.gamestore.repository.DesarrolladoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladoraService {

    private final DesarrolladoraRepository repository;

    public DesarrolladoraService(DesarrolladoraRepository repository) {
        this.repository = repository;
    }

    // Listar todas
    public List<Desarrolladora> listarTodas() {
        return repository.findAll();
    }

    // Crear desarrolladora
    public Desarrolladora crear(Desarrolladora desarrolladora) {

        if (desarrolladora.getNombre() == null ||
                desarrolladora.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        return repository.save(desarrolladora);
    }

    public Desarrolladora obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Desarrolladora no encontrada"));
    }
}
