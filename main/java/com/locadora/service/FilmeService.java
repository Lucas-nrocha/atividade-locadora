package com.locadora.service;

import com.locadora.dto.filme.FilmeRequestDTO;
import com.locadora.dto.filme.FilmeResponseDTO;
import com.locadora.model.Filme;
import com.locadora.repository.FilmeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public FilmeResponseDTO create(FilmeRequestDTO req) {
        Filme f = new Filme();
        f.setTitulo(req.getTitulo());
        f.setGenero(req.getGenero());
        f.setDiretor(req.getDiretor());
        Filme saved = repository.save(f);
        return toResponse(saved);
    }

    public List<FilmeResponseDTO> listAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public boolean existsByTitulo(String titulo) {
        return repository.existsByTitulo(titulo);
    }

    private FilmeResponseDTO toResponse(Filme f) {
        return new FilmeResponseDTO(f.getId(), f.getTitulo(), f.getGenero(), f.getDiretor());
    }
}