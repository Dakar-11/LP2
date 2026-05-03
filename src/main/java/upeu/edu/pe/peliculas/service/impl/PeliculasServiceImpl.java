package upeu.edu.pe.peliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upeu.edu.pe.peliculas.dto.PeliculaDTOs;
import upeu.edu.pe.peliculas.entity.*;
import upeu.edu.pe.peliculas.exception.ResourceNotFoundException;
import upeu.edu.pe.peliculas.mapper.PeliculaMapper;
import upeu.edu.pe.peliculas.repository.*;
import upeu.edu.pe.peliculas.service.PeliculasService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PeliculasServiceImpl implements PeliculasService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;
    private final PeliculaMapper peliculaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaDTOs.Response> findAll() {
        return peliculaRepository.findAll().stream()
                .map(peliculaMapper::toResponse)
                .collect(Collectors.toList());
    }

    // --- ENDPOINT ESTRELLA LOGIC ---
    @Override
    @Transactional
    public PeliculaDTOs.Response crearConGeneros(PeliculaDTOs.RequestConGeneros request) {
        Director director = directorRepository.findById(request.getDirectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));

        Pelicula pelicula = peliculaMapper.toEntity(request);
        pelicula.setDirector(director);

        List<PeliculaGenero> relaciones = request.getGeneroIds().stream().map(generoId -> {
            Genero genero = generoRepository.findById(generoId)
                    .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado: " + generoId));
            return PeliculaGenero.builder()
                    .pelicula(pelicula)
                    .genero(genero)
                    .build();
        }).collect(Collectors.toList());

        pelicula.getPeliculaGeneros().addAll(relaciones);
        Pelicula savedPelicula = peliculaRepository.save(pelicula);

        return peliculaMapper.toResponse(savedPelicula);
    }
}