package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {
    List<Rol> findByNivel(Rol.Nivel nivel);
}

