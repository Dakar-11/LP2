package upeu.edu.pe.peliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "generos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(length = 300)
    private String descripcion;
}