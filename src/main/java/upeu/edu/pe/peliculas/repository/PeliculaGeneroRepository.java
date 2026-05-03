package upeu.edu.pe.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.peliculas.entity.PeliculaGenero;
import java.util.UUID;
public interface PeliculaGeneroRepository extends JpaRepository<PeliculaGenero, UUID> {}