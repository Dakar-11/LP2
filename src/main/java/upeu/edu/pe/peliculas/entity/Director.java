package upeu.edu.pe.peliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "directores")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Director {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(length = 100)
    private String nacionalidad;

    private Integer anyoNacimiento;
}