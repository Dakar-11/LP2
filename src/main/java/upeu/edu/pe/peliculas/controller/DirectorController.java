package upeu.edu.pe.peliculas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upeu.edu.pe.peliculas.dto.DirectorDTOs;
import upeu.edu.pe.peliculas.service.DirectorService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {

    private final DirectorService directorService;

    @GetMapping
    public ResponseEntity<List<DirectorDTOs.Response>> getAll() {
        return ResponseEntity.ok(directorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorDTOs.Response> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(directorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<DirectorDTOs.Response> create(@Valid @RequestBody DirectorDTOs.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(directorService.save(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorDTOs.Response> update(@PathVariable UUID id, @Valid @RequestBody DirectorDTOs.Request request) {
        return ResponseEntity.ok(directorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        directorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}