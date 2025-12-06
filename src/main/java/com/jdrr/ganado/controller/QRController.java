package com.jdrr.ganado.controller;

import com.jdrr.ganado.dto.QRDTO;
import com.jdrr.ganado.dto.QRRequest;
import com.jdrr.ganado.service.QRService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/qr")
@RequiredArgsConstructor
public class QRController {
    
    private final QRService qrService;
    
    @GetMapping
    public ResponseEntity<List<QRDTO>> findAll() {
        return ResponseEntity.ok(qrService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<QRDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(qrService.findById(id));
    }
    
    @GetMapping("/codigo/{codigoQr}")
    public ResponseEntity<QRDTO> findByCodigoQr(@PathVariable String codigoQr) {
        return ResponseEntity.ok(qrService.findByCodigoQr(codigoQr));
    }
    
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<QRDTO>> findByTenantId(@PathVariable Integer tenantId) {
        return ResponseEntity.ok(qrService.findByTenantId(tenantId));
    }
    
    @PostMapping
    public ResponseEntity<QRDTO> create(@Valid @RequestBody QRRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(qrService.create(request));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<QRDTO> update(@PathVariable Integer id, @Valid @RequestBody QRRequest request) {
        return ResponseEntity.ok(qrService.update(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        qrService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

