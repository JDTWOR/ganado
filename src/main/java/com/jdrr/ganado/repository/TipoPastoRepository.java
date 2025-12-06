package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.TipoPasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoPastoRepository extends JpaRepository<TipoPasto, Integer> {
}

