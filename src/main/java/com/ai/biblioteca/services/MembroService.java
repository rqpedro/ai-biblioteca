package com.ai.biblioteca.services;

import com.ai.biblioteca.dtos.MembroDTO;
import com.ai.biblioteca.entities.Membro;
import com.ai.biblioteca.exceptions.DatabaseException;
import com.ai.biblioteca.exceptions.ResourceNotFoundException;
import com.ai.biblioteca.repositories.MembroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MembroService {
    @Autowired
    private MembroRepository repository;

    @Transactional(readOnly = true)
    public MembroDTO findById(Long id) {
        Membro entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new MembroDTO(entity);
    }

    @Transactional(readOnly = true)
    public Page<MembroDTO> findAll(Pageable pageable) {
        Page<Membro> result = repository.findAll(pageable);
        return result.map(MembroDTO::new);
    }

    @Transactional
    public MembroDTO insert(MembroDTO dto) {
        Membro entity = new Membro();
        copyDtoToEntity(dto, entity);
        entity = repository.save(entity);
        return new MembroDTO(entity);
    }

    @Transactional
    public MembroDTO update(Long id, MembroDTO dto) {
        try {
            Membro entity = repository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = repository.save(entity);
            return new MembroDTO(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }

    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado.");
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Falha de integridade referencial");
        }
    }


    private void copyDtoToEntity(MembroDTO dto, Membro entity) {
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
    }


}
