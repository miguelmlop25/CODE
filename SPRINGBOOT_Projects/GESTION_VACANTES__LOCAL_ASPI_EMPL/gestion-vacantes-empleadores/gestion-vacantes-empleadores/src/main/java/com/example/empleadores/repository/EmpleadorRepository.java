package com.example.empleadores.repository;

import com.example.empleadores.model.Empleador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadorRepository extends JpaRepository<Empleador, Long> {

    /**
     * Busca un empleador por correo electrónico
     */
    Optional<Empleador> findByCorreo(String correo);

    /**
     * Lista todos los empleadores activos
     */
    List<Empleador> findByActivoTrue();

    /**
     * Lista todos los empleadores inactivos
     */
    List<Empleador> findByActivoFalse();

    /**
     * Busca empleadores por nombre de empresa (búsqueda parcial)
     */
    List<Empleador> findByEmpresaContainingIgnoreCase(String empresa);

    /**
     * Verifica si existe un empleador con un correo específico
     */
    boolean existsByCorreo(String correo);
}