package com.example.reclutadores_v1.repositories;



import com.example.reclutadores_v1.models.Reclutador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReclutadorRepository extends JpaRepository<Reclutador, Long> {
    // Con solo extender JpaRepository, Spring Data nos provee los métodos
    // como findAll(), findById(), save(), deleteById(), etc.
}