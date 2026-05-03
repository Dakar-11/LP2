package upeu.edu.pe.peliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upeu.edu.pe.peliculas.dto.DirectorDTOs;
import upeu.edu.pe.peliculas.entity.Director;
import upeu.edu.pe.peliculas.exception.ResourceNotFoundException;
import upeu.edu.pe.peliculas.mapper.DirectorMapper;
import upeu.edu.pe.peliculas.repository.DirectorRepository;
import upeu.edu.pe.peliculas.service.DirectorService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DirectorServiceImpl implements DirectorService {

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DirectorDTOs.Response> findAll() {
        return directorRepository.findAll().stream()
                .map(directorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DirectorDTOs.Response findById(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));
        return directorMapper.toResponse(director);
    }

    @Override
    @Transactional
    public DirectorDTOs.Response save(DirectorDTOs.Request request) {
        Director director = directorMapper.toEntity(request);
        return directorMapper.toResponse(directorRepository.save(director));
    }

    @Override
    @Transactional
    public DirectorDTOs.Response update(UUID id, DirectorDTOs.Request request) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));

        director.setNombre(request.getNombre());
        director.setNacionalidad(request.getNacionalidad());
        director.setAnyoNacimiento(request.getAnyoNacimiento());

        return directorMapper.toResponse(directorRepository.save(director));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));
        directorRepository.delete(director);
    }
}