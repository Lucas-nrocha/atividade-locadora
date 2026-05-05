package com.locadora.controller;

import com.locadora.dto.LocacaoRequestDTO;
import com.locadora.dto.LocacaoResponseDTO;
import com.locadora.model.Cliente;
import com.locadora.model.Filme;
import com.locadora.model.Locacao;
import com.locadora.repository.ClienteRepository;
import com.locadora.repository.FilmeRepository;
import com.locadora.repository.LocacaoRepository;
import com.locadora.service.LocacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {

    private final LocacaoRepository locacaoRepository;
    private final ClienteRepository clienteRepository;
    private final FilmeRepository filmeRepository;
    private final LocacaoService locacaoService;

    public LocacaoController(LocacaoRepository locacaoRepository,
                             ClienteRepository clienteRepository,
                             FilmeRepository filmeRepository,
                             LocacaoService locacaoService) {
        this.locacaoRepository = locacaoRepository;
        this.clienteRepository = clienteRepository;
        this.filmeRepository = filmeRepository;
        this.locacaoService = locacaoService;
    }

    @PostMapping
    public ResponseEntity<?> alugar(@Valid @RequestBody LocacaoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId()).orElse(null);
        if (cliente == null) {
            return ResponseEntity.status(404).body(Map.of("erro", "Cliente não encontrado com id: " + dto.getClienteId()));
        }

        Filme filme = filmeRepository.findById(dto.getFilmeId()).orElse(null);
        if (filme == null) {
            return ResponseEntity.status(404).body(Map.of("erro", "Filme não encontrado com id: " + dto.getFilmeId()));
        }

        boolean jaAlugado = locacaoRepository.existsByFilmeAndDevolvidoFalse(filme);
        if (jaAlugado) {
            return ResponseEntity.status(409).body(Map.of("erro", "Filme já está alugado"));
        }

        Locacao l = new Locacao();
        l.setCliente(cliente);
        l.setFilme(filme);
        LocalDate dataLoc = dto.getDataLocacao() != null ? dto.getDataLocacao() : LocalDate.now();
        l.setDataLocacao(dataLoc);
        l.setDataDevolucao(dataLoc.plusDays(3));
        l.setDevolvido(false);

        Locacao salvo = locacaoService.save(l);
        return ResponseEntity.status(201).body(toResponse(salvo));
    }

    @GetMapping
    public ResponseEntity<List<LocacaoResponseDTO>> listar() {
        List<LocacaoResponseDTO> lista = locacaoService.listAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        var maybe = locacaoService.findById(id);
        if (maybe.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Locação não encontrada com id: " + id));
        }
        return ResponseEntity.ok(toResponse(maybe.get()));
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<?> devolver(@PathVariable Long id) {
        var maybe = locacaoService.findById(id);
        if (maybe.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Locação não encontrada com id: " + id));
        }

        Locacao loc = maybe.get();
        if (loc.isDevolvido()) {
            return ResponseEntity.status(409).body(Map.of("erro", "Locação já foi devolvida"));
        }

        loc.setDevolvido(true);
        loc.setDataDevolucao(LocalDate.now());
        Locacao saved = locacaoService.save(loc);
        return ResponseEntity.ok(toResponse(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        var maybe = locacaoService.findById(id);
        if (maybe.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("erro", "Locação não encontrada com id: " + id));
        }
        locacaoService.delete(maybe.get());
        return ResponseEntity.noContent().build();
    }

    private LocacaoResponseDTO toResponse(Locacao l) {
        return new LocacaoResponseDTO(
                l.getId(),
                l.getCliente() != null ? l.getCliente().getId() : null,
                l.getFilme() != null ? l.getFilme().getId() : null,
                l.getCliente() != null ? l.getCliente().getNome() : null,
                l.getFilme() != null ? l.getFilme().getTitulo() : null,
                l.getDataLocacao(),
                l.getDataDevolucao(),
                l.isDevolvido()
        );
    }
}