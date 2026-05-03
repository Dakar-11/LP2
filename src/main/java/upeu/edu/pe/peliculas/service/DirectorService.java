package upeu.edu.pe.peliculas.service;

import upeu.edu.pe.peliculas.dto.DirectorDTOs;
import java.util.List;
import java.util.UUID;

public interface DirectorService {
    List<DirectorDTOs.Response> findAll();
    DirectorDTOs.Response findById(UUID id);
    DirectorDTOs.Response save(DirectorDTOs.Request request);
    DirectorDTOs.Response update(UUID id, DirectorDTOs.Request request);
    void delete(UUID id);
}