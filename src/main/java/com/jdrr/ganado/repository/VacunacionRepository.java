package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Vacunacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacunacionRepository extends JpaRepository<Vacunacion, Integer> {
    List<Vacunacion> findByTenantId(Integer tenantId);
    List<Vacunacion> findByAnimalId(Integer animalId);
    List<Vacunacion> findByEstado(Vacunacion.Estado estado);
    List<Vacunacion> findByResponsableId(Integer responsableId);
}

