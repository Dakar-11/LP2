package upeu.edu.pe.peliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "peliculas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pelicula {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String sinopsis;

    @Column(nullable = false)
    private Integer anyoEstreno;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @Column(length = 10)
    private String clasificacion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "director_id")
    private Director director;

    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}