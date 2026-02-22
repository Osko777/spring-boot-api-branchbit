package com.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.examen.modelo.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar por username para el login
    Optional<Usuario> findByUsername(String username);

    // Incrementar intentos fallidos
    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.intentos = u.intentos + 1 WHERE u.username = :username")
    void incrementarIntentos(@Param("username") String username);

    // Bloquear cuenta
    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.bloqueo = 1 WHERE u.username = :username")
    void bloquearCuenta(@Param("username") String username);

    // Reiniciar intentos al login exitoso
    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.intentos = 0 WHERE u.username = :username")
    void reiniciarIntentos(@Param("username") String username);
}