package upeu.edu.pe.peliculas.service;

import upeu.edu.pe.peliculas.dto.GeneroDTOs;
import java.util.List;
import java.util.UUID;

public interface GeneroService {
    List<GeneroDTOs.Response> findAll();
    GeneroDTOs.Response findById(UUID id);
    GeneroDTOs.Response save(GeneroDTOs.Request request);
    GeneroDTOs.Response update(UUID id, GeneroDTOs.Request request);
    void delete(UUID id);
}