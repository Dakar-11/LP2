package upeu.edu.pe.peliculas.service;

import upeu.edu.pe.peliculas.dto.PeliculaDTOs;
import java.util.List;
import java.util.UUID;

public interface PeliculasService {
    List<PeliculaDTOs.Response> findAll();
    PeliculaDTOs.Response crearConGeneros(PeliculaDTOs.RequestConGeneros request);
}