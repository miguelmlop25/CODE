package com.example.gestion_vacantes.repository;


import com.example.gestion_vacantes.model.Aspirante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AspiranteRepository extends JpaRepository<Aspirante, Long> {

    Optional<Aspirante> findByCorreo(String correo);
}
