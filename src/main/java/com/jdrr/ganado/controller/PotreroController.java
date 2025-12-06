package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.PotreroDTO;
import com.jdrr.ganado.dto.PotreroRequest;
import com.jdrr.ganado.service.PotreroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/potreros")
@RequiredArgsConstructor
public class PotreroController {
    
    private final PotreroService potreroService;
    
    @GetMapping
    public ResponseEntity<List<PotreroDTO>> findAll() {
        return ResponseEntity.ok(potreroService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PotreroDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(potreroService.findById(id));
    }
    
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<PotreroDTO>> findByTenantId(@PathVariable Integer tenantId) {
        return ResponseEntity.ok(potreroService.findByTenantId(tenantId));
    }
    
    @PostMapping
    public ResponseEntity<PotreroDTO> create(@Valid @RequestBody PotreroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(potreroService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PotreroDTO> update(@PathVariable Integer id, @Valid @RequestBody PotreroRequest request) {
        return ResponseEntity.ok(potreroService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        potreroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

