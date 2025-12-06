package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    Optional<Persona> findByEmail(String email);
    List<Persona> findByTenantId(Integer tenantId);
    boolean existsByEmail(String email);
}

