package upeu.edu.pe.peliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upeu.edu.pe.peliculas.dto.GeneroDTOs;
import upeu.edu.pe.peliculas.entity.Genero;
import upeu.edu.pe.peliculas.exception.ResourceNotFoundException;
import upeu.edu.pe.peliculas.mapper.GeneroMapper;
import upeu.edu.pe.peliculas.repository.GeneroRepository;
import upeu.edu.pe.peliculas.service.GeneroService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;
    private final GeneroMapper generoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<GeneroDTOs.Response> findAll() {
        return generoRepository.findAll().stream()
                .map(generoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public GeneroDTOs.Response findById(UUID id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado"));
        return generoMapper.toResponse(genero);
    }

    @Override
    @Transactional
    public GeneroDTOs.Response save(GeneroDTOs.Request request) {
        Genero genero = generoMapper.toEntity(request);
        return generoMapper.toResponse(generoRepository.save(genero));
    }

    @Override
    @Transactional
    public GeneroDTOs.Response update(UUID id, GeneroDTOs.Request request) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado"));

        genero.setNombre(request.getNombre());
        genero.setDescripcion(request.getDescripcion());

        return generoMapper.toResponse(generoRepository.save(genero));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado"));
        generoRepository.delete(genero);
    }
}