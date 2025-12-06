package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.TenantDTO;
import com.jdrr.ganado.dto.TenantRequest;
import com.jdrr.ganado.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tenants")
@RequiredArgsConstructor
public class TenantController {
    
    private final TenantService tenantService;
    
    @GetMapping
    public ResponseEntity<List<TenantDTO>> findAll() {
        return ResponseEntity.ok(tenantService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TenantDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(tenantService.findById(id));
    }
    
    @GetMapping("/codigo/{codigoTenant}")
    public ResponseEntity<TenantDTO> findByCodigoTenant(@PathVariable String codigoTenant) {
        return ResponseEntity.ok(tenantService.findByCodigoTenant(codigoTenant));
    }
    
    @PostMapping
    public ResponseEntity<TenantDTO> create(@Valid @RequestBody TenantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tenantService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TenantDTO> update(@PathVariable Integer id, @Valid @RequestBody TenantRequest request) {
        return ResponseEntity.ok(tenantService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        tenantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

