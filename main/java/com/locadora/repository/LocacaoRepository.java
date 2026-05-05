package com.locadora.repository;

import com.locadora.model.Filme;
import com.locadora.model.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocacaoRepository extends JpaRepository<Locacao, Long> {

    boolean existsByFilmeAndDevolvidoFalse(Filme filme);
}
