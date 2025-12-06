package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.QR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QRRepository extends JpaRepository<QR, Integer> {
    Optional<QR> findByCodigoQr(String codigoQr);
    List<QR> findByTenantId(Integer tenantId);
    List<QR> findByGanadoId(Integer ganadoId);
    boolean existsByCodigoQr(String codigoQr);
}

