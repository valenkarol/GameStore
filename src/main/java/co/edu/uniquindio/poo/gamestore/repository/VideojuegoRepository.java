package co.edu.uniquindio.poo.gamestore.repository;

import co.edu.uniquindio.poo.gamestore.model.Genero;
import co.edu.uniquindio.poo.gamestore.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {

    List<Videojuego> findByGenero(Genero genero);

    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    @Query("SELECT v FROM Videojuego v WHERE v.precio BETWEEN :min AND :max")
    List<Videojuego> buscarPorRangoPrecio(Double min, Double max);

    @Query(value = "SELECT * FROM videojuegos ORDER BY fecha_creacion DESC LIMIT 5",
            nativeQuery = true)
    List<Videojuego> ultimosCinco();
}
