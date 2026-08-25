package com.ai.biblioteca.dtos;

import com.ai.biblioteca.entities.Emprestimo;
import com.ai.biblioteca.entities.Livro;
import com.ai.biblioteca.entities.Membro;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class EmprestimoDTO {
    private Long livroId;
    private Long membroId;
    @NotNull(message = "Campo requerido")
    private LocalDate dataEmprestimo;
    @NotNull(message = "Campo requerido")
    private LocalDate dataDevolucao;

    public EmprestimoDTO() {
    }

    public EmprestimoDTO(Long livroId, Long membroId, LocalDate dataEmprestimo, LocalDate dataDevolucao) {
        this.livroId = livroId;
        this.membroId = membroId;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public EmprestimoDTO(Emprestimo entity) {
        livroId = entity.getLivro().getId();
        membroId = entity.getMembro().getId();
        dataEmprestimo = entity.getDataEmprestimo();
        dataDevolucao = entity.getDataDevolucao();
    }

    public Long getLivroId() {
        return livroId;
    }

    public Long getMembroId() {
        return membroId;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }
}
