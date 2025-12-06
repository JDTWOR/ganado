package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.VacunacionDTO;
import com.jdrr.ganado.dto.VacunacionRequest;
import com.jdrr.ganado.service.VacunacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacunaciones")
@RequiredArgsConstructor
public class VacunacionController {
    
    private final VacunacionService vacunacionService;
    
    @GetMapping
    public ResponseEntity<List<VacunacionDTO>> findAll() {
        return ResponseEntity.ok(vacunacionService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VacunacionDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(vacunacionService.findById(id));
    }
    
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<VacunacionDTO>> findByTenantId(@PathVariable Integer tenantId) {
        return ResponseEntity.ok(vacunacionService.findByTenantId(tenantId));
    }
    
    @GetMapping("/animal/{animalId}")
    public ResponseEntity<List<VacunacionDTO>> findByAnimalId(@PathVariable Integer animalId) {
        return ResponseEntity.ok(vacunacionService.findByAnimalId(animalId));
    }
    
    @PostMapping
    public ResponseEntity<VacunacionDTO> create(@Valid @RequestBody VacunacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vacunacionService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VacunacionDTO> update(@PathVariable Integer id, @Valid @RequestBody VacunacionRequest request) {
        return ResponseEntity.ok(vacunacionService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        vacunacionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

