package com.example.reclutadores_crud.repository;


import com.example.reclutadores_crud.entity.Reclutador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReclutadorRepository extends JpaRepository<Reclutador, Long> {
}