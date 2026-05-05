package com.locadora.service;

import com.locadora.dto.ClienteRequestDTO;
import com.locadora.dto.ClienteResponseDTO;
import com.locadora.model.Cliente;
import com.locadora.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ClienteResponseDTO create(ClienteRequestDTO req) {
        Cliente c = new Cliente();
        c.setNome(req.getNome());
        c.setEmail(req.getEmail());
        Cliente saved = repository.save(c);
        return toResponse(saved);
    }

    public List<ClienteResponseDTO> listAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Optional<ClienteResponseDTO> findById(Long id) {
        return repository.findById(id).map(this::toResponse);
    }

    @Transactional
    public Optional<ClienteResponseDTO> update(Long id, ClienteRequestDTO req) {
        return repository.findById(id).map(existing -> {
            existing.setNome(req.getNome());
            existing.setEmail(req.getEmail());
            Cliente saved = repository.save(existing);
            return toResponse(saved);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return repository.findById(id).map(existing -> {
            repository.delete(existing);
            return true;
        }).orElse(false);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    private ClienteResponseDTO toResponse(Cliente c) {
        return new ClienteResponseDTO(c.getId(), c.getNome(), c.getEmail());
    }
}