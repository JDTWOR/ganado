package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.EstadoGanado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoGanadoRepository extends JpaRepository<EstadoGanado, Integer> {
}

