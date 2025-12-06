package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.PersonaDTO;
import com.jdrr.ganado.dto.PersonaRequest;
import com.jdrr.ganado.entity.Persona;
import com.jdrr.ganado.entity.Rol;
import com.jdrr.ganado.entity.Tenant;
import com.jdrr.ganado.repository.PersonaRepository;
import com.jdrr.ganado.repository.RolRepository;
import com.jdrr.ganado.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonaService {
    
    private final PersonaRepository personaRepository;
    private final TenantRepository tenantRepository;
    private final RolRepository rolRepository;
    
    public List<PersonaDTO> findAll() {
        return personaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<PersonaDTO> findByTenantId(Integer tenantId) {
        return personaRepository.findByTenantId(tenantId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public PersonaDTO findById(Integer id) {
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
        return toDTO(persona);
    }
    
    public PersonaDTO create(PersonaRequest request) {
        if (request.getEmail() != null && personaRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Ya existe una persona con el email: " + request.getEmail());
        }
        
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
        
        Persona persona = new Persona();
        persona.setTenant(tenant);
        
        if (request.getRolId() != null) {
            Rol rol = rolRepository.findById(request.getRolId())
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + request.getRolId()));
            persona.setRol(rol);
        }
        
        persona.setPrimerNombre(request.getPrimerNombre());
        persona.setSegundoNombre(request.getSegundoNombre());
        persona.setPrimerApellido(request.getPrimerApellido());
        persona.setSegundoApellido(request.getSegundoApellido());
        persona.setEmail(request.getEmail());
        persona.setTelefono(request.getTelefono());
        
        return toDTO(personaRepository.save(persona));
    }
    
    public PersonaDTO update(Integer id, PersonaRequest request) {
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
        
        if (request.getEmail() != null && !persona.getEmail().equals(request.getEmail()) &&
            personaRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Ya existe una persona con el email: " + request.getEmail());
        }
        
        if (request.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(request.getTenantId())
                    .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
            persona.setTenant(tenant);
        }
        
        if (request.getRolId() != null) {
            Rol rol = rolRepository.findById(request.getRolId())
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + request.getRolId()));
            persona.setRol(rol);
        }
        
        persona.setPrimerNombre(request.getPrimerNombre());
        persona.setSegundoNombre(request.getSegundoNombre());
        persona.setPrimerApellido(request.getPrimerApellido());
        persona.setSegundoApellido(request.getSegundoApellido());
        persona.setEmail(request.getEmail());
        persona.setTelefono(request.getTelefono());
        
        return toDTO(personaRepository.save(persona));
    }
    
    public void delete(Integer id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con id: " + id);
        }
        personaRepository.deleteById(id);
    }
    
    private PersonaDTO toDTO(Persona persona) {
        return new PersonaDTO(
                persona.getId(),
                persona.getRol() != null ? persona.getRol().getId() : null,
                persona.getTenant().getId(),
                persona.getPrimerNombre(),
                persona.getSegundoNombre(),
                persona.getPrimerApellido(),
                persona.getSegundoApellido(),
                persona.getEmail(),
                persona.getTelefono(),
                persona.getFechaCreacion()
        );
    }
}

