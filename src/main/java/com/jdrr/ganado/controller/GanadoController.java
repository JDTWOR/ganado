package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.GanadoDTO;
import com.jdrr.ganado.dto.GanadoRequest;
import com.jdrr.ganado.service.GanadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ganado")
@RequiredArgsConstructor
public class GanadoController {
    
    private final GanadoService ganadoService;
    
    @GetMapping
    public ResponseEntity<List<GanadoDTO>> findAll() {
        return ResponseEntity.ok(ganadoService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GanadoDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(ganadoService.findById(id));
    }
    
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<GanadoDTO>> findByTenantId(@PathVariable Integer tenantId) {
        return ResponseEntity.ok(ganadoService.findByTenantId(tenantId));
    }
    
    @PostMapping
    public ResponseEntity<GanadoDTO> create(@Valid @RequestBody GanadoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ganadoService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<GanadoDTO> update(@PathVariable Integer id, @Valid @RequestBody GanadoRequest request) {
        return ResponseEntity.ok(ganadoService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        ganadoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

