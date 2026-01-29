package com.example.crud_reclutadores.repositories;


import com.example.crud_reclutadores.models.Reclutador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReclutadorRepository extends JpaRepository<Reclutador, Long> {
    // Spring Data JPA implementa automáticamente los métodos CRUD [cite: 281]
}