package com.locadora.dto.locacao;

import java.time.LocalDate;

public class LocacaoResponseDTO {

    private Long id;
    private Long clienteId;
    private Long filmeId;
    private String clienteNome;
    private String filmeTitulo;
    private LocalDate dataLocacao;
    private LocalDate dataDevolucao;
    private boolean devolvido;

    public LocacaoResponseDTO() {}

    public LocacaoResponseDTO(Long id, Long clienteId, Long filmeId, String clienteNome, String filmeTitulo,
                              LocalDate dataLocacao, LocalDate dataDevolucao, boolean devolvido) {
        this.id = id;
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.clienteNome = clienteNome;
        this.filmeTitulo = filmeTitulo;
        this.dataLocacao = dataLocacao;
        this.dataDevolucao = dataDevolucao;
        this.devolvido = devolvido;
    }

    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public Long getFilmeId() { return filmeId; }
    public String getClienteNome() { return clienteNome; }
    public String getFilmeTitulo() { return filmeTitulo; }
    public LocalDate getDataLocacao() { return dataLocacao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isDevolvido() { return devolvido; }
}