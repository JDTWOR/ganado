package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.TenantDTO;
import com.jdrr.ganado.dto.TenantRequest;
import com.jdrr.ganado.entity.Tenant;
import com.jdrr.ganado.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TenantService {
    
    private final TenantRepository tenantRepository;
    
    public List<TenantDTO> findAll() {
        return tenantRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public TenantDTO findById(Integer id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + id));
        return toDTO(tenant);
    }
    
    public TenantDTO findByCodigoTenant(String codigoTenant) {
        Tenant tenant = tenantRepository.findByCodigoTenant(codigoTenant)
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con código: " + codigoTenant));
        return toDTO(tenant);
    }
    
    public TenantDTO create(TenantRequest request) {
        if (tenantRepository.existsByCodigoTenant(request.getCodigoTenant())) {
            throw new RuntimeException("Ya existe un tenant con el código: " + request.getCodigoTenant());
        }
        
        Tenant tenant = new Tenant();
        tenant.setNombre(request.getNombre());
        tenant.setCodigoTenant(request.getCodigoTenant());
        tenant.setEstado(request.getEstado());
        
        return toDTO(tenantRepository.save(tenant));
    }
    
    public TenantDTO update(Integer id, TenantRequest request) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + id));
        
        if (!tenant.getCodigoTenant().equals(request.getCodigoTenant()) &&
            tenantRepository.existsByCodigoTenant(request.getCodigoTenant())) {
            throw new RuntimeException("Ya existe un tenant con el código: " + request.getCodigoTenant());
        }
        
        tenant.setNombre(request.getNombre());
        tenant.setCodigoTenant(request.getCodigoTenant());
        tenant.setEstado(request.getEstado());
        
        return toDTO(tenantRepository.save(tenant));
    }
    
    public void delete(Integer id) {
        if (!tenantRepository.existsById(id)) {
            throw new RuntimeException("Tenant no encontrado con id: " + id);
        }
        tenantRepository.deleteById(id);
    }
    
    private TenantDTO toDTO(Tenant tenant) {
        return new TenantDTO(
                tenant.getId(),
                tenant.getNombre(),
                tenant.getCodigoTenant(),
                tenant.getEstado(),
                tenant.getFechaCreacion(),
                tenant.getFechaActualizacion()
        );
    }
}

