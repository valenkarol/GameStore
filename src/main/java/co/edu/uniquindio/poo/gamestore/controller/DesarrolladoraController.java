package co.edu.uniquindio.poo.gamestore.controller;

import co.edu.uniquindio.poo.gamestore.model.Desarrolladora;
import co.edu.uniquindio.poo.gamestore.service.DesarrolladoraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    private final DesarrolladoraService service;

    public DesarrolladoraController(DesarrolladoraService service) {
        this.service = service;
    }

    // GET - Listar todas
    @GetMapping
    public List<Desarrolladora> listar() {
        return service.listarTodas();
    }

    // POST - Crear desarrolladora
    @PostMapping
    public ResponseEntity<Desarrolladora> crear(
            @RequestBody Desarrolladora desarrolladora) {

        Desarrolladora nueva = service.crear(desarrolladora);

        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }
}
