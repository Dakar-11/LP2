package upeu.edu.pe.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.peliculas.entity.Pelicula;
import java.util.UUID;
public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {}