package upeu.edu.pe.peliculas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upeu.edu.pe.peliculas.dto.PeliculaDTOs;
import upeu.edu.pe.peliculas.service.PeliculasService;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculasService peliculasService;

    @GetMapping
    public ResponseEntity<List<PeliculaDTOs.Response>> getAll() {
        return ResponseEntity.ok(peliculasService.findAll());
    }


    @PostMapping("/con-generos")
    public ResponseEntity<PeliculaDTOs.Response> createConGeneros(@Valid @RequestBody PeliculaDTOs.RequestConGeneros request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculasService.crearConGeneros(request));
    }
}