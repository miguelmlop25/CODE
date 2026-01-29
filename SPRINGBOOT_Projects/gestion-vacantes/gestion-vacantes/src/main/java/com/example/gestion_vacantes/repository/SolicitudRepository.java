package com.example.gestion_vacantes.repository;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Solicitud;
import com.example.gestion_vacantes.model.Vacante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {

    List<Solicitud> findByAspirante(Aspirante aspirante);

    List<Solicitud> findByVacante(Vacante vacante);

    Optional<Solicitud> findByAspiranteAndVacante(Aspirante aspirante, Vacante vacante);

    boolean existsByAspiranteAndVacante(Aspirante aspirante, Vacante vacante);

    // Contar solicitudes con entrevista pendiente para un aspirante
    @Query("SELECT COUNT(s) FROM Solicitud s WHERE s.aspirante = :aspirante " +
            "AND s.fechaEntrevista IS NOT NULL AND s.fechaEntrevista > CURRENT_TIMESTAMP")
    long countEntrevistasPendientes(@Param("aspirante") Aspirante aspirante);
}