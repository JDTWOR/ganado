package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Ganado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GanadoRepository extends JpaRepository<Ganado, Integer> {
    List<Ganado> findByTenantId(Integer tenantId);
    List<Ganado> findByPotreroId(Integer potreroId);
    List<Ganado> findByPersonaId(Integer personaId);
    List<Ganado> findByEstadoId(Integer estadoId);
    List<Ganado> findBySexo(Ganado.Sexo sexo);
}

