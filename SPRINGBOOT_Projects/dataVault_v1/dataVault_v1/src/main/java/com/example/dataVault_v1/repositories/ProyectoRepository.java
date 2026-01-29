package com.example.dataVault_v1.repositories;


import com.example.dataVault_v1.models.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    // Ya tienes métodos CRUD listos (save, findById, findAll, deleteById, etc.)
}
