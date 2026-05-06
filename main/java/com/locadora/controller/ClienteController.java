package com.locadora.controller;

import com.locadora.dto.cliente.ClienteRequestDTO;
import com.locadora.dto.cliente.ClienteResponseDTO;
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

}