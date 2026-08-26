package com.ai.biblioteca.services;

import com.ai.biblioteca.dtos.CategoriaDTO;
import com.ai.biblioteca.entities.Categoria;
import com.ai.biblioteca.exceptions.DatabaseException;
import com.ai.biblioteca.exceptions.ResourceNotFoundException;
import com.ai.biblioteca.repositories.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository repository;

    @Transactional(readOnly = true)
    public CategoriaDTO findById(Long id) {
        Categoria categoria = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new CategoriaDTO(categoria);
    }

    @Transactional(readOnly = true)
    public Page<CategoriaDTO> findAll(Pageable pageable) {
        Page<Categoria> result = repository.findAll(pageable);
        return result.map(CategoriaDTO::new);
    }

    @Transactional
    public CategoriaDTO insert(CategoriaDTO dto) {
        Categoria entity = new Categoria();
        copyDtoToEntity(dto, entity);
        repository.save(entity);
        return new CategoriaDTO(entity);
    }

    @Transactional
    public CategoriaDTO update(Long id, CategoriaDTO dto) {
        try {
            Categoria entity = repository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            repository.save(entity);
            return new CategoriaDTO(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não encontrado.");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Falha de integridade referencial");
        }
    }

    private void copyDtoToEntity(CategoriaDTO dto, Categoria entity) {
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
    }

}
