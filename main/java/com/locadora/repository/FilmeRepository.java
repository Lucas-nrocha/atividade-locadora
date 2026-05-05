package com.locadora.repository;

import com.locadora.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

    Optional<Filme> findByTitulo(String titulo);

    boolean existsByTitulo(String titulo);
}