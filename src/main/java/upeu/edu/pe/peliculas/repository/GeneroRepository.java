package upeu.edu.pe.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.peliculas.entity.Genero;
import java.util.UUID;
public interface GeneroRepository extends JpaRepository<Genero, UUID> {}