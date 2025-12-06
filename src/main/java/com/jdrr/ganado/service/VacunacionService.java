package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.VacunacionDTO;
import com.jdrr.ganado.dto.VacunacionRequest;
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
public class VacunacionService {
    
    private final VacunacionRepository vacunacionRepository;
    private final TenantRepository tenantRepository;
    private final GanadoRepository ganadoRepository;
    private final TipoVacunaRepository tipoVacunaRepository;
    private final PersonaRepository personaRepository;
    
    public List<VacunacionDTO> findAll() {
        return vacunacionRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<VacunacionDTO> findByTenantId(Integer tenantId) {
        return vacunacionRepository.findByTenantId(tenantId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<VacunacionDTO> findByAnimalId(Integer animalId) {
        return vacunacionRepository.findByAnimalId(animalId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public VacunacionDTO findById(Integer id) {
        Vacunacion vacunacion = vacunacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacunación no encontrada con id: " + id));
        return toDTO(vacunacion);
    }
    
    public VacunacionDTO create(VacunacionRequest request) {
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
        
        Vacunacion vacunacion = new Vacunacion();
        vacunacion.setTenant(tenant);
        
        if (request.getAnimalId() != null) {
            Ganado animal = ganadoRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal no encontrado con id: " + request.getAnimalId()));
            vacunacion.setAnimal(animal);
        }
        
        if (request.getTipoVacunaId() != null) {
            TipoVacuna tipoVacuna = tipoVacunaRepository.findById(request.getTipoVacunaId())
                    .orElseThrow(() -> new RuntimeException("Tipo de vacuna no encontrado con id: " + request.getTipoVacunaId()));
            vacunacion.setTipoVacuna(tipoVacuna);
        }
        
        if (request.getResponsableId() != null) {
            Persona responsable = personaRepository.findById(request.getResponsableId())
                    .orElseThrow(() -> new RuntimeException("Persona responsable no encontrada con id: " + request.getResponsableId()));
            vacunacion.setResponsable(responsable);
        }
        
        vacunacion.setNombreAnimal(request.getNombreAnimal());
        vacunacion.setFechaInicio(request.getFechaInicio());
        vacunacion.setFechaFin(request.getFechaFin());
        vacunacion.setFechaAplicacion(request.getFechaAplicacion());
        vacunacion.setProximaDosis(request.getProximaDosis());
        vacunacion.setEstado(request.getEstado());
        
        return toDTO(vacunacionRepository.save(vacunacion));
    }
    
    public VacunacionDTO update(Integer id, VacunacionRequest request) {
        Vacunacion vacunacion = vacunacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacunación no encontrada con id: " + id));
        
        if (request.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(request.getTenantId())
                    .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
            vacunacion.setTenant(tenant);
        }
        
        if (request.getAnimalId() != null) {
            Ganado animal = ganadoRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal no encontrado con id: " + request.getAnimalId()));
            vacunacion.setAnimal(animal);
        }
        
        if (request.getTipoVacunaId() != null) {
            TipoVacuna tipoVacuna = tipoVacunaRepository.findById(request.getTipoVacunaId())
                    .orElseThrow(() -> new RuntimeException("Tipo de vacuna no encontrado con id: " + request.getTipoVacunaId()));
            vacunacion.setTipoVacuna(tipoVacuna);
        }
        
        if (request.getResponsableId() != null) {
            Persona responsable = personaRepository.findById(request.getResponsableId())
                    .orElseThrow(() -> new RuntimeException("Persona responsable no encontrada con id: " + request.getResponsableId()));
            vacunacion.setResponsable(responsable);
        }
        
        vacunacion.setNombreAnimal(request.getNombreAnimal());
        vacunacion.setFechaInicio(request.getFechaInicio());
        vacunacion.setFechaFin(request.getFechaFin());
        vacunacion.setFechaAplicacion(request.getFechaAplicacion());
        vacunacion.setProximaDosis(request.getProximaDosis());
        vacunacion.setEstado(request.getEstado());
        
        return toDTO(vacunacionRepository.save(vacunacion));
    }
    
    public void delete(Integer id) {
        if (!vacunacionRepository.existsById(id)) {
            throw new RuntimeException("Vacunación no encontrada con id: " + id);
        }
        vacunacionRepository.deleteById(id);
    }
    
    private VacunacionDTO toDTO(Vacunacion vacunacion) {
        return new VacunacionDTO(
                vacunacion.getId(),
                vacunacion.getAnimal() != null ? vacunacion.getAnimal().getId() : null,
                vacunacion.getTipoVacuna() != null ? vacunacion.getTipoVacuna().getId() : null,
                vacunacion.getResponsable() != null ? vacunacion.getResponsable().getId() : null,
                vacunacion.getTenant().getId(),
                vacunacion.getNombreAnimal(),
                vacunacion.getFechaInicio(),
                vacunacion.getFechaFin(),
                vacunacion.getFechaAplicacion(),
                vacunacion.getProximaDosis(),
                vacunacion.getEstado()
        );
    }
}

