package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.PotreroDTO;
import com.jdrr.ganado.dto.PotreroRequest;
import com.jdrr.ganado.entity.Persona;
import com.jdrr.ganado.entity.Potrero;
import com.jdrr.ganado.entity.Tenant;
import com.jdrr.ganado.entity.TipoPasto;
import com.jdrr.ganado.repository.PersonaRepository;
import com.jdrr.ganado.repository.PotreroRepository;
import com.jdrr.ganado.repository.TenantRepository;
import com.jdrr.ganado.repository.TipoPastoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PotreroService {
    
    private final PotreroRepository potreroRepository;
    private final TenantRepository tenantRepository;
    private final TipoPastoRepository tipoPastoRepository;
    private final PersonaRepository personaRepository;
    
    public List<PotreroDTO> findAll() {
        return potreroRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<PotreroDTO> findByTenantId(Integer tenantId) {
        return potreroRepository.findByTenantId(tenantId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public PotreroDTO findById(Integer id) {
        Potrero potrero = potreroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Potrero no encontrado con id: " + id));
        return toDTO(potrero);
    }
    
    public PotreroDTO create(PotreroRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
        
        Potrero potrero = new Potrero();
        potrero.setTenant(tenant);
        
        if (request.getTipoPastoId() != null) {
            TipoPasto tipoPasto = tipoPastoRepository.findById(request.getTipoPastoId())
                    .orElseThrow(() -> new RuntimeException("Tipo de pasto no encontrado con id: " + request.getTipoPastoId()));
            potrero.setTipoPasto(tipoPasto);
        }
        
        if (request.getResponsableId() != null) {
            Persona responsable = personaRepository.findById(request.getResponsableId())
                    .orElseThrow(() -> new RuntimeException("Persona responsable no encontrada con id: " + request.getResponsableId()));
            potrero.setResponsable(responsable);
        }
        
        potrero.setNombre(request.getNombre());
        potrero.setCapacidad(request.getCapacidad());
        potrero.setHectareas(request.getHectareas());
        potrero.setOcupacion(request.getOcupacion());
        potrero.setDescripcion(request.getDescripcion());
        potrero.setEstado(request.getEstado());
        
        return toDTO(potreroRepository.save(potrero));
    }
    
    public PotreroDTO update(Integer id, PotreroRequest request) {
        Potrero potrero = potreroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Potrero no encontrado con id: " + id));
        
        if (request.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(request.getTenantId())
                    .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
            potrero.setTenant(tenant);
        }
        
        if (request.getTipoPastoId() != null) {
            TipoPasto tipoPasto = tipoPastoRepository.findById(request.getTipoPastoId())
                    .orElseThrow(() -> new RuntimeException("Tipo de pasto no encontrado con id: " + request.getTipoPastoId()));
            potrero.setTipoPasto(tipoPasto);
        }
        
        if (request.getResponsableId() != null) {
            Persona responsable = personaRepository.findById(request.getResponsableId())
                    .orElseThrow(() -> new RuntimeException("Persona responsable no encontrada con id: " + request.getResponsableId()));
            potrero.setResponsable(responsable);
        }
        
        potrero.setNombre(request.getNombre());
        potrero.setCapacidad(request.getCapacidad());
        potrero.setHectareas(request.getHectareas());
        potrero.setOcupacion(request.getOcupacion());
        potrero.setDescripcion(request.getDescripcion());
        potrero.setEstado(request.getEstado());
        
        return toDTO(potreroRepository.save(potrero));
    }
    
    public void delete(Integer id) {
        if (!potreroRepository.existsById(id)) {
            throw new RuntimeException("Potrero no encontrado con id: " + id);
        }
        potreroRepository.deleteById(id);
    }
    
    private PotreroDTO toDTO(Potrero potrero) {
        return new PotreroDTO(
                potrero.getId(),
                potrero.getTipoPasto() != null ? potrero.getTipoPasto().getId() : null,
                potrero.getResponsable() != null ? potrero.getResponsable().getId() : null,
                potrero.getTenant().getId(),
                potrero.getNombre(),
                potrero.getCapacidad(),
                potrero.getHectareas(),
                potrero.getOcupacion(),
                potrero.getDescripcion(),
                potrero.getEstado()
        );
    }
}

