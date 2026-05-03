package upeu.edu.pe.peliculas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upeu.edu.pe.peliculas.dto.GeneroDTOs;
import upeu.edu.pe.peliculas.service.GeneroService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/generos")
@RequiredArgsConstructor
public class GeneroController {

    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<GeneroDTOs.Response>> getAll() {
        return ResponseEntity.ok(generoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroDTOs.Response> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(generoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<GeneroDTOs.Response> create(@Valid @RequestBody GeneroDTOs.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(generoService.save(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroDTOs.Response> update(@PathVariable UUID id, @Valid @RequestBody GeneroDTOs.Request request) {
        return ResponseEntity.ok(generoService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        generoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}