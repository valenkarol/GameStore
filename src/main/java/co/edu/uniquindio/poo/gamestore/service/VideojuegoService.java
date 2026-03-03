package co.edu.uniquindio.poo.gamestore.service;

import co.edu.uniquindio.poo.gamestore.exception.ResourceNotFoundException;
import co.edu.uniquindio.poo.gamestore.model.Desarrolladora;
import co.edu.uniquindio.poo.gamestore.model.Videojuego;
import co.edu.uniquindio.poo.gamestore.repository.DesarrolladoraRepository;
import co.edu.uniquindio.poo.gamestore.repository.VideojuegoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VideojuegoService {

    private final VideojuegoRepository repository;
    private final DesarrolladoraRepository desarrolladoraRepository;

    public VideojuegoService(VideojuegoRepository repository,
                             DesarrolladoraRepository desarrolladoraRepository) {
        this.repository = repository;
        this.desarrolladoraRepository = desarrolladoraRepository;
    }

    private void validar(Videojuego videojuego) {

        if (videojuego.getTitulo() == null ||
                videojuego.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }

        if (videojuego.getPrecio() == null ||
                videojuego.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (videojuego.getDesarrolladora() == null ||
                videojuego.getDesarrolladora().getId() == null) {
            throw new IllegalArgumentException("Debe asignar una desarrolladora válida");
        }

        boolean existe = desarrolladoraRepository
                .existsById(videojuego.getDesarrolladora().getId());

        if (!existe) {
            throw new ResourceNotFoundException("La desarrolladora no existe");
        }
    }

    private void calcularIva(Videojuego videojuego) {
        videojuego.setPrecioConIva(videojuego.getPrecio() * 1.19);
    }

    private void calcularIvaLista(List<Videojuego> lista) {
        lista.forEach(this::calcularIva);
    }

    public List<Videojuego> listarTodos() {
        List<Videojuego> lista = repository.findAll();
        calcularIvaLista(lista);
        return lista;
    }

    public Videojuego obtenerPorId(Long id) {
        Videojuego videojuego = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Videojuego no encontrado"));

        calcularIva(videojuego);
        return videojuego;
    }

    public Videojuego crear(Videojuego videojuego) {

        validar(videojuego);

        //Obtener desarrolladora completa
        Desarrolladora desarrolladora = desarrolladoraRepository
                .findById(videojuego.getDesarrolladora().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("La desarrolladora no existe"));

        videojuego.setDesarrolladora(desarrolladora);

        Videojuego guardado = repository.save(videojuego);

        calcularIva(guardado);

        return guardado;
    }

    public Videojuego actualizar(Long id, Videojuego nuevo) {

        Videojuego existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Videojuego no encontrado"));

        validar(nuevo);

        existente.setTitulo(nuevo.getTitulo());
        existente.setPrecio(nuevo.getPrecio());
        existente.setGenero(nuevo.getGenero());
        existente.setCodigoRegistro(nuevo.getCodigoRegistro());
        Desarrolladora desarrolladora = desarrolladoraRepository
                .findById(nuevo.getDesarrolladora().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("La desarrolladora no existe"));

        existente.setDesarrolladora(desarrolladora);

        Videojuego actualizado = repository.save(existente);

        calcularIva(actualizado);

        return actualizado;
    }

    public void eliminar(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Videojuego no encontrado");
        }

        repository.deleteById(id);
    }

    public Videojuego aplicarDescuento(Long id, Double porcentaje) {

        if (porcentaje <= 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Porcentaje inválido");
        }

        Videojuego videojuego = obtenerPorId(id);

        double nuevoPrecio = videojuego.getPrecio()
                - (videojuego.getPrecio() * porcentaje / 100);

        videojuego.setPrecio(nuevoPrecio);

        Videojuego actualizado = repository.save(videojuego);

        calcularIva(actualizado);

        return actualizado;
    }

}
