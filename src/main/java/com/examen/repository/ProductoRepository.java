package com.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examen.modelo.Producto;

import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Para la vista pública por code
    Optional<Producto> findByCode(String code);

    // Verificar si ya existe un code
    boolean existsByCode(String code);
}