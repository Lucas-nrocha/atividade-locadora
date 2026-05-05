package com.locadora.controller;

import com.locadora.dto.ClienteRequestDTO;
import com.locadora.dto.ClienteResponseDTO;
import com.locadora.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody ClienteRequestDTO request) {
        if (service.existsByEmail(request.getEmail())) {
            return ResponseEntity.status(409).body(Map.of("erro", "Email já cadastrado"));
        }
        ClienteResponseDTO created = service.create(request);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listar() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        var maybe = service.findById(id);
        if (maybe.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Cliente não encontrado com id: " + id));
        }
        return ResponseEntity.ok(maybe.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO request) {
        // se email alterado e já existe outro com esse email -> conflito
        if (service.existsByEmail(request.getEmail())) {
            var maybe = service.findById(id);
            if (maybe.isPresent()) {
                ClienteResponseDTO current = maybe.get();
                if (!current.getEmail().equalsIgnoreCase(request.getEmail())) {
                    return ResponseEntity.status(409).body(Map.of("erro", "Email já cadastrado por outro cliente"));
                }
            }
        }

        var updated = service.update(id, request);
        if (updated.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Cliente não encontrado com id: " + id));
        }
        return ResponseEntity.ok(updated.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (!deleted) {
            return ResponseEntity.status(404).body(Map.of("erro", "Cliente não encontrado com id: " + id));
        }
        return ResponseEntity.ok(Map.of("mensagem", "Cliente deletado com sucesso"));
    }
}