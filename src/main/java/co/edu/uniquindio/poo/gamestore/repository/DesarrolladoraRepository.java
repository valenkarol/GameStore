package co.edu.uniquindio.poo.gamestore.repository;

import co.edu.uniquindio.poo.gamestore.model.Desarrolladora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesarrolladoraRepository extends JpaRepository<Desarrolladora, Long> {
}
