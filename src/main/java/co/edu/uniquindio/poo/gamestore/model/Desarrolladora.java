package co.edu.uniquindio.poo.gamestore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

import lombok.*;

@Entity
@Table(name = "desarrolladoras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Desarrolladora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String sitioWeb;

    @OneToMany(mappedBy = "desarrolladora")
    @JsonIgnore
    private List<Videojuego> videojuegos;


}
