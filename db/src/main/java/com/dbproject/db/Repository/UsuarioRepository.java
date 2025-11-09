package com.dbproject.db.Repository;

import com.dbproject.db.Entity.UsuarioEntity; // Importa tu clase de entidad
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    UsuarioEntity findByEmail(String email);
}