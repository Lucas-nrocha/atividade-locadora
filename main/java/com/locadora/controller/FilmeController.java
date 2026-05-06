package com.locadora.controller;

import com.locadora.dto.filme.FilmeRequestDTO;
import com.locadora.dto.filme.FilmeResponseDTO;
import com.locadora.service.FilmeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody FilmeRequestDTO request) {
        if (service.existsByTitulo(request.getTitulo())) {
            return ResponseEntity.status(409).body(Map.of("erro", "Filme com este título já existe"));
        }
        FilmeResponseDTO criado = service.create(request);
        return ResponseEntity.status(201).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<FilmeResponseDTO>> listar() {
        return ResponseEntity.ok(service.listAll());
    }

}