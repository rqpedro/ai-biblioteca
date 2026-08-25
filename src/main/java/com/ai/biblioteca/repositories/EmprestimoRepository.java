package com.ai.biblioteca.repositories;

import com.ai.biblioteca.entities.Emprestimo;
import com.ai.biblioteca.entities.EmprestimoPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, EmprestimoPK> {
}
