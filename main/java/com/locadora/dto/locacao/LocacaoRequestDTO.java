package com.locadora.dto.locacao;

import java.time.LocalDate;

public class LocacaoRequestDTO {

    private Long clienteId;
    private Long filmeId;
    private LocalDate dataLocacao;

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public Long getFilmeId() { return filmeId; }
    public void setFilmeId(Long filmeId) { this.filmeId = filmeId; }

    public LocalDate getDataLocacao() { return dataLocacao; }
    public void setDataLocacao(LocalDate dataLocacao) { this.dataLocacao = dataLocacao; }
}