package com.locadora.dto.filme;

public class FilmeResponseDTO {

    private Long id;
    private String titulo;
    private String genero;
    private String diretor;

    public FilmeResponseDTO() {}

    public FilmeResponseDTO(Long id, String titulo, String genero, String diretor) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.diretor = diretor;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public String getDiretor() { return diretor; }
}