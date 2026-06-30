package com.mx.Animales.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Animales.entidadSeguridad.UserSeguridad;
import java.util.Optional;


public interface UsuarioSeguridadDao extends JpaRepository<UserSeguridad, Integer> {
    Optional<UserSeguridad> findByUsername(String username);
}
