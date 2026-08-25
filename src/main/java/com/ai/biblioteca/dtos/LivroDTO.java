package com.ai.biblioteca.dtos;

import com.ai.biblioteca.entities.Livro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LivroDTO {
    private Long id;
    @NotBlank(message = "Campo requerido")
    private String titulo;
    @NotNull(message = "Campo requerido")
    private Integer anoPublicacao;
    private AutorDTO autor;

    public LivroDTO() {
    }

    public LivroDTO(Long id, String titulo, Integer anoPublicacao, AutorDTO autor) {
        this.id = id;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
    }

    public LivroDTO(Livro entity) {
        id = entity.getId();
        titulo = entity.getTitulo();
        anoPublicacao = entity.getAnoPublicacao();
        autor = new AutorDTO(entity.getAutor());
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public AutorDTO getAutor() {
        return autor;
    }
}
