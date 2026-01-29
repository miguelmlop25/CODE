package com.example.gestion_vacantes.repository;


import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.EstadoVacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacanteRepository extends JpaRepository<Vacante, Long> {

    List<Vacante> findByEmpleador(Empleador empleador);

    List<Vacante> findByEstado(EstadoVacante estado);

    // Búsqueda con filtros para aspirantes
    @Query("SELECT v FROM Vacante v WHERE v.estado = :estado " +
            "AND (:ubicacion IS NULL OR LOWER(v.ubicacion) LIKE LOWER(CONCAT('%', :ubicacion, '%'))) " +
            "AND (:tipoTrabajo IS NULL OR v.tipoTrabajo = :tipoTrabajo) " +
            "AND (:palabraClave IS NULL OR LOWER(v.titulo) LIKE LOWER(CONCAT('%', :palabraClave, '%')) " +
            "OR LOWER(v.descripcion) LIKE LOWER(CONCAT('%', :palabraClave, '%')))")
    List<Vacante> buscarVacantes(
            @Param("estado") EstadoVacante estado,
            @Param("ubicacion") String ubicacion,
            @Param("tipoTrabajo") TipoTrabajo tipoTrabajo,
            @Param("palabraClave") String palabraClave
    );
}