package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.GanadoDTO;
import com.jdrr.ganado.dto.GanadoRequest;
import com.jdrr.ganado.entity.*;
import com.jdrr.ganado.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GanadoService {
    
    private final GanadoRepository ganadoRepository;
    private final TenantRepository tenantRepository;
    private final PotreroRepository potreroRepository;
    private final PersonaRepository personaRepository;
    private final EstadoGanadoRepository estadoGanadoRepository;
    
    public List<GanadoDTO> findAll() {
        return ganadoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<GanadoDTO> findByTenantId(Integer tenantId) {
        return ganadoRepository.findByTenantId(tenantId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public GanadoDTO findById(Integer id) {
        Ganado ganado = ganadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ganado no encontrado con id: " + id));
        return toDTO(ganado);
    }
    
    public GanadoDTO create(GanadoRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
        
        Ganado ganado = new Ganado();
        ganado.setTenant(tenant);
        
        if (request.getPotreroId() != null) {
            Potrero potrero = potreroRepository.findById(request.getPotreroId())
                    .orElseThrow(() -> new RuntimeException("Potrero no encontrado con id: " + request.getPotreroId()));
            ganado.setPotrero(potrero);
        }
        
        if (request.getPersonaId() != null) {
            Persona persona = personaRepository.findById(request.getPersonaId())
                    .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + request.getPersonaId()));
            ganado.setPersona(persona);
        }
        
        if (request.getEstadoId() != null) {
            EstadoGanado estado = estadoGanadoRepository.findById(request.getEstadoId())
                    .orElseThrow(() -> new RuntimeException("Estado no encontrado con id: " + request.getEstadoId()));
            ganado.setEstado(estado);
        }
        
        ganado.setNombre(request.getNombre());
        ganado.setPeso(request.getPeso());
        ganado.setRaza(request.getRaza());
        ganado.setFechaNacimiento(request.getFechaNacimiento());
        ganado.setSexo(request.getSexo());
        
        return toDTO(ganadoRepository.save(ganado));
    }
    
    public GanadoDTO update(Integer id, GanadoRequest request) {
        Ganado ganado = ganadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ganado no encontrado con id: " + id));
        
        if (request.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(request.getTenantId())
                    .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
            ganado.setTenant(tenant);
        }
        
        if (request.getPotreroId() != null) {
            Potrero potrero = potreroRepository.findById(request.getPotreroId())
                    .orElseThrow(() -> new RuntimeException("Potrero no encontrado con id: " + request.getPotreroId()));
            ganado.setPotrero(potrero);
        }
        
        if (request.getPersonaId() != null) {
            Persona persona = personaRepository.findById(request.getPersonaId())
                    .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + request.getPersonaId()));
            ganado.setPersona(persona);
        }
        
        if (request.getEstadoId() != null) {
            EstadoGanado estado = estadoGanadoRepository.findById(request.getEstadoId())
                    .orElseThrow(() -> new RuntimeException("Estado no encontrado con id: " + request.getEstadoId()));
            ganado.setEstado(estado);
        }
        
        ganado.setNombre(request.getNombre());
        ganado.setPeso(request.getPeso());
        ganado.setRaza(request.getRaza());
        ganado.setFechaNacimiento(request.getFechaNacimiento());
        ganado.setSexo(request.getSexo());
        
        return toDTO(ganadoRepository.save(ganado));
    }
    
    public void delete(Integer id) {
        if (!ganadoRepository.existsById(id)) {
            throw new RuntimeException("Ganado no encontrado con id: " + id);
        }
        ganadoRepository.deleteById(id);
    }
    
    private GanadoDTO toDTO(Ganado ganado) {
        return new GanadoDTO(
                ganado.getId(),
                ganado.getPotrero() != null ? ganado.getPotrero().getId() : null,
                ganado.getPersona() != null ? ganado.getPersona().getId() : null,
                ganado.getEstado() != null ? ganado.getEstado().getId() : null,
                ganado.getTenant().getId(),
                ganado.getNombre(),
                ganado.getPeso(),
                ganado.getRaza(),
                ganado.getFechaNacimiento(),
                ganado.getSexo(),
                ganado.getFechaCreacion(),
                ganado.getFechaActualizacion()
        );
    }
}

