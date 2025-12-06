package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.TipoVacuna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoVacunaRepository extends JpaRepository<TipoVacuna, Integer> {
}

