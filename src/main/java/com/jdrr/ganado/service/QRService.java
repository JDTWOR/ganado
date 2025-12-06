package com.jdrr.ganado.service;

import com.jdrr.ganado.dto.QRDTO;
import com.jdrr.ganado.dto.QRRequest;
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
public class QRService {
    
    private final QRRepository qrRepository;
    private final TenantRepository tenantRepository;
    private final GanadoRepository ganadoRepository;
    private final PersonaRepository personaRepository;
    
    public List<QRDTO> findAll() {
        return qrRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<QRDTO> findByTenantId(Integer tenantId) {
        return qrRepository.findByTenantId(tenantId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public QRDTO findByCodigoQr(String codigoQr) {
        QR qr = qrRepository.findByCodigoQr(codigoQr)
                .orElseThrow(() -> new RuntimeException("QR no encontrado con código: " + codigoQr));
        return toDTO(qr);
    }
    
    public QRDTO findById(Integer id) {
        QR qr = qrRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QR no encontrado con id: " + id));
        return toDTO(qr);
    }
    
    public QRDTO create(QRRequest request) {
        if (qrRepository.existsByCodigoQr(request.getCodigoQr())) {
            throw new RuntimeException("Ya existe un QR con el código: " + request.getCodigoQr());
        }
        
        Tenant tenant = tenantRepository.findById(request.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
        
        QR qr = new QR();
        qr.setTenant(tenant);
        qr.setCodigoQr(request.getCodigoQr());
        
        if (request.getGanadoId() != null) {
            Ganado ganado = ganadoRepository.findById(request.getGanadoId())
                    .orElseThrow(() -> new RuntimeException("Ganado no encontrado con id: " + request.getGanadoId()));
            qr.setGanado(ganado);
        }
        
        if (request.getPersonaEncargadoId() != null) {
            Persona encargado = personaRepository.findById(request.getPersonaEncargadoId())
                    .orElseThrow(() -> new RuntimeException("Persona encargado no encontrada con id: " + request.getPersonaEncargadoId()));
            qr.setPersonaEncargado(encargado);
        }
        
        if (request.getPersonaDuenoId() != null) {
            Persona dueno = personaRepository.findById(request.getPersonaDuenoId())
                    .orElseThrow(() -> new RuntimeException("Persona dueño no encontrada con id: " + request.getPersonaDuenoId()));
            qr.setPersonaDueno(dueno);
        }
        
        return toDTO(qrRepository.save(qr));
    }
    
    public QRDTO update(Integer id, QRRequest request) {
        QR qr = qrRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QR no encontrado con id: " + id));
        
        if (!qr.getCodigoQr().equals(request.getCodigoQr()) &&
            qrRepository.existsByCodigoQr(request.getCodigoQr())) {
            throw new RuntimeException("Ya existe un QR con el código: " + request.getCodigoQr());
        }
        
        if (request.getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(request.getTenantId())
                    .orElseThrow(() -> new RuntimeException("Tenant no encontrado con id: " + request.getTenantId()));
            qr.setTenant(tenant);
        }
        
        if (request.getGanadoId() != null) {
            Ganado ganado = ganadoRepository.findById(request.getGanadoId())
                    .orElseThrow(() -> new RuntimeException("Ganado no encontrado con id: " + request.getGanadoId()));
            qr.setGanado(ganado);
        }
        
        if (request.getPersonaEncargadoId() != null) {
            Persona encargado = personaRepository.findById(request.getPersonaEncargadoId())
                    .orElseThrow(() -> new RuntimeException("Persona encargado no encontrada con id: " + request.getPersonaEncargadoId()));
            qr.setPersonaEncargado(encargado);
        }
        
        if (request.getPersonaDuenoId() != null) {
            Persona dueno = personaRepository.findById(request.getPersonaDuenoId())
                    .orElseThrow(() -> new RuntimeException("Persona dueño no encontrada con id: " + request.getPersonaDuenoId()));
            qr.setPersonaDueno(dueno);
        }
        
        qr.setCodigoQr(request.getCodigoQr());
        
        return toDTO(qrRepository.save(qr));
    }
    
    public void delete(Integer id) {
        if (!qrRepository.existsById(id)) {
            throw new RuntimeException("QR no encontrado con id: " + id);
        }
        qrRepository.deleteById(id);
    }
    
    private QRDTO toDTO(QR qr) {
        return new QRDTO(
                qr.getId(),
                qr.getGanado() != null ? qr.getGanado().getId() : null,
                qr.getPersonaEncargado() != null ? qr.getPersonaEncargado().getId() : null,
                qr.getPersonaDueno() != null ? qr.getPersonaDueno().getId() : null,
                qr.getTenant().getId(),
                qr.getCodigoQr(),
                qr.getFechaCreacion(),
                qr.getFechaActualizacion()
        );
    }
}

