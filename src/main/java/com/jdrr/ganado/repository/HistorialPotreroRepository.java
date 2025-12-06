package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.HistorialPotrero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistorialPotreroRepository extends JpaRepository<HistorialPotrero, Integer> {
    List<HistorialPotrero> findByPotreroId(Integer potreroId);
    List<HistorialPotrero> findByTenantId(Integer tenantId);
    List<HistorialPotrero> findByTipoEvento(HistorialPotrero.TipoEvento tipoEvento);
}

