package com.ai.biblioteca.repositories;

import com.ai.biblioteca.entities.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}
