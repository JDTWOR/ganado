package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Potrero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PotreroRepository extends JpaRepository<Potrero, Integer> {
    List<Potrero> findByTenantId(Integer tenantId);
    List<Potrero> findByTenantIdAndEstado(Integer tenantId, Potrero.Estado estado);
    List<Potrero> findByResponsableId(Integer responsableId);
}

