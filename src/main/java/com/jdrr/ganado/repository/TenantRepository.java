package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Integer> {
    Optional<Tenant> findByCodigoTenant(String codigoTenant);
    boolean existsByCodigoTenant(String codigoTenant);
}

