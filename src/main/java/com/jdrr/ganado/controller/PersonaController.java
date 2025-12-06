package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.PersonaDTO;
import com.jdrr.ganado.dto.PersonaRequest;
import com.jdrr.ganado.service.PersonaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
@RequiredArgsConstructor
public class PersonaController {
    
    private final PersonaService personaService;
    
    @GetMapping
    public ResponseEntity<List<PersonaDTO>> findAll() {
        return ResponseEntity.ok(personaService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(personaService.findById(id));
    }
    
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<PersonaDTO>> findByTenantId(@PathVariable Integer tenantId) {
        return ResponseEntity.ok(personaService.findByTenantId(tenantId));
    }
    
    @PostMapping
    public ResponseEntity<PersonaDTO> create(@Valid @RequestBody PersonaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PersonaDTO> update(@PathVariable Integer id, @Valid @RequestBody PersonaRequest request) {
        return ResponseEntity.ok(personaService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        personaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

