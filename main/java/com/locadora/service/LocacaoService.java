package com.locadora.service;

import com.locadora.model.Locacao;
import com.locadora.repository.LocacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocacaoService {

    private final LocacaoRepository repository;

    public LocacaoService(LocacaoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Locacao save(Locacao l) {
        return repository.save(l);
    }

    public List<Locacao> listAll() {
        return repository.findAll();
    }

    public Optional<Locacao> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public void delete(Locacao l) {
        repository.delete(l);
    }

    public boolean existsByFilmeAndDevolvidoFalse(com.locadora.model.Filme filme) {
        return repository.existsByFilmeAndDevolvidoFalse(filme);
    }
}