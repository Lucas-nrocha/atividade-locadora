package com.locadora.dto.filme;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FilmeRequestDTO {

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 250, message = "Título tem tamanho máximo de 250 caracteres")
    private String titulo;

    @NotBlank(message = "Gênero é obrigatório")
    @Size(max = 100, message = "Gênero tem tamanho máximo de 100 caracteres")
    private String genero;

    @NotBlank(message = "Diretor é obrigatório")
    @Size(max = 150, message = "Diretor tem tamanho máximo de 150 caracteres")
    private String diretor;

    public FilmeRequestDTO() {}

    public FilmeRequestDTO(String titulo, String genero, String diretor) {
        this.titulo = titulo;
        this.genero = genero;
        this.diretor = diretor;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
}