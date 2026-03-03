package co.edu.uniquindio.poo.gamestore.controller;

import co.edu.uniquindio.poo.gamestore.model.Videojuego;
import co.edu.uniquindio.poo.gamestore.service.VideojuegoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;


@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    private final VideojuegoService service;

    public VideojuegoController(VideojuegoService service) {
        this.service = service;
    }

    // GET - Listar todos
    @GetMapping
    public List<Videojuego> listar() {
        return service.listarTodos();
    }

    // GET por ID
    @GetMapping("/{id}")
    public Videojuego obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // POST - Crear videojuego
    @PostMapping
    public ResponseEntity<Videojuego> crear(
            @RequestBody Videojuego videojuego) {

        Videojuego nuevo = service.crear(videojuego);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // PUT - Actualizar completo
    @PutMapping("/{id}")
    public Videojuego actualizar(@PathVariable Long id,
                                 @RequestBody Videojuego videojuego) {

        return service.actualizar(id, videojuego);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    // GET buscar por título
    @GetMapping("/buscar")
    public List<Videojuego> buscarPorTitulo(
            @RequestParam String titulo) {

        return service.listarTodos()
                .stream()
                .filter(v -> v.getTitulo()
                        .toLowerCase()
                        .contains(titulo.toLowerCase()))
                .toList();
    }

    // GET rango de precio
    @GetMapping("/rango-precio")
    public List<Videojuego> rangoPrecio(
            @RequestParam Double min,
            @RequestParam Double max) {

        return service.listarTodos()
                .stream()
                .filter(v -> v.getPrecio() >= min &&
                        v.getPrecio() <= max)
                .toList();
    }

    // PATCH aplicar descuento
    @PatchMapping("/{id}/descuento")
    public Videojuego aplicarDescuento(
            @PathVariable Long id,
            @RequestParam Double porcentaje) {

        return service.aplicarDescuento(id, porcentaje);
    }
}
