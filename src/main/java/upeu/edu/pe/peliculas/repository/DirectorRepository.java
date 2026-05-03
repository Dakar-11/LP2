package upeu.edu.pe.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.peliculas.entity.Director;
import java.util.UUID;
public interface DirectorRepository extends JpaRepository<Director, UUID> {}