package com.ai.biblioteca.services;

import com.ai.biblioteca.dtos.AutorDTO;
import com.ai.biblioteca.entities.Autor;
import com.ai.biblioteca.exceptions.DatabaseException;
import com.ai.biblioteca.exceptions.ResourceNotFoundException;
import com.ai.biblioteca.repositories.AutorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AutorService {

    @Autowired
    private AutorRepository repository;

    @Transactional(readOnly = true)
    public AutorDTO findById(Long id) {
        Autor autor = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new AutorDTO(autor);
    }

    @Transactional(readOnly = true)
    public Page<AutorDTO> findAll(Pageable pageable) {
        Page<Autor> result = repository.findAll(pageable);
        return result.map(AutorDTO::new);
    }

    @Transactional
    public AutorDTO insert(AutorDTO dto) {
        Autor entity = new Autor();
        copyDtoToEntity(dto, entity);
        repository.save(entity);
        return new AutorDTO(entity);
    }

    @Transactional
    public AutorDTO update(Long id, AutorDTO dto) {
        try {
            Autor entity = repository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = repository.save(entity);
            return new AutorDTO(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não encontrado");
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

    private void copyDtoToEntity(AutorDTO dto, Autor entity) {
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setNacionalidade(dto.getNacionalidade());
    }

}





