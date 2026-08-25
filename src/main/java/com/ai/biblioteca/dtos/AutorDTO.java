package com.ai.biblioteca.dtos;


import com.ai.biblioteca.entities.Autor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class AutorDTO {

    private Long id;
    @Size(min = 3, max = 80, message = "Nome precisa ter de 3 a 80 caracteres")
    @NotBlank(message = "Campo Requerido")
    private String nome;
    @NotBlank(message = "Campo Requerido")
    private String nacionalidade;

    public AutorDTO() {
    }

    public AutorDTO(Long id, String nome, String nacionalidade) {
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public AutorDTO(Autor entity) {
        id = entity.getId();;
        nome = entity.getNome();
        nacionalidade = entity.getNacionalidade();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }
}
