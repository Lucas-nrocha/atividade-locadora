package com.locadora.controller;

import com.locadora.dto.FilmeRequestDTO;
import com.locadora.dto.FilmeResponseDTO;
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

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        var maybe = service.findById(id);
        if (maybe.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Filme não encontrado com id: " + id));
        }
        return ResponseEntity.ok(maybe.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody FilmeRequestDTO request) {
        // se alterar título e já existir outro com esse título -> 409 conflito
        if (service.existsByTitulo(request.getTitulo())) {
            var maybeCurrent = service.findById(id);
            if (maybeCurrent.isPresent()) {
                FilmeResponseDTO current = maybeCurrent.get();
                if (!current.getTitulo().equalsIgnoreCase(request.getTitulo())) {
                    return ResponseEntity.status(409).body(Map.of("erro", "Outro filme com este título já existe"));
                }
            }
        }

        var updated = service.update(id, request);
        if (updated.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Filme não encontrado com id: " + id));
        }
        return ResponseEntity.ok(updated.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (!deleted) {
            return ResponseEntity.status(404).body(Map.of("erro", "Filme não encontrado com id: " + id));
        }
        return ResponseEntity.ok(Map.of("mensagem", "Filme deletado com sucesso"));
    }
}