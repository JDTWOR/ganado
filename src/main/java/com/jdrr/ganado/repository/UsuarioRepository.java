package com.jdrr.ganado.repository;

import com.jdrr.ganado.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByPersonaId(Integer personaId);
    List<Usuario> findByTenantId(Integer tenantId);
    List<Usuario> findByEstado(Usuario.Estado estado);
}

