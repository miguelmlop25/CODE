package com.example.aspirantes.repository;

import com.example.aspirantes.model.Aspirante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AspiranteRepository extends JpaRepository<Aspirante, Long> {

    /**
     * Busca un aspirante por correo electrónico
     */
    Optional<Aspirante> findByCorreo(String correo);

    /**
     * Lista todos los aspirantes activos
     */
    List<Aspirante> findByActivoTrue();

    /**
     * Lista todos los aspirantes inactivos
     */
    List<Aspirante> findByActivoFalse();

    /**
     * Busca aspirantes por habilidades (búsqueda parcial)
     */
    List<Aspirante> findByHabilidadesContainingIgnoreCase(String habilidad);

    /**
     * Verifica si existe un aspirante con un correo específico
     */
    boolean existsByCorreo(String correo);
}