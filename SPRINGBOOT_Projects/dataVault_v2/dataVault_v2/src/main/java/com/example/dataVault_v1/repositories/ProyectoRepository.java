package com.example.dataVault_v1.repositories;

import com.example.dataVault_v1.models.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    // Puedes agregar métodos de consulta personalizados aquí si los necesitas
}
