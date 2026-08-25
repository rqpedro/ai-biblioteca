package com.ai.biblioteca.controllers;

import com.ai.biblioteca.dtos.AutorDTO;
import com.ai.biblioteca.services.AutorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;


@RestController
@RequestMapping(value = "/autores") // ROTA WEB
public class AutorController {

    @Autowired
    private AutorService service;

    @GetMapping(value = "/{id}") // Rota web + PARAMETRO
    public ResponseEntity<AutorDTO> findById(@PathVariable Long id) {
        AutorDTO dto = service.findById(id); // BUSCA MÉTODO NO SERVICE
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<Page<AutorDTO>> findAll(Pageable pageable) {
        Page<AutorDTO> dto = service.findAll(pageable);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<AutorDTO> insert(@Valid @RequestBody AutorDTO dto) {
        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<AutorDTO> update(@PathVariable Long id, @Valid @RequestBody AutorDTO dto) {
        dto = service.update(id, dto);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
            return ResponseEntity.noContent().build();
    }

}
