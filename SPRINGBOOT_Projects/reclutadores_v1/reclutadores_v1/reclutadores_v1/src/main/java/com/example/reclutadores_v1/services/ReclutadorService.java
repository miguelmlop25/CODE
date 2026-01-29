package com.example.reclutadores_v1.services;


import com.example.reclutadores_v1.models.Reclutador;
import java.util.List;
import java.util.Optional;

public interface ReclutadorService {
    List<Reclutador> listarTodos();
    Optional<Reclutador> obtenerPorId(Long id);
    Reclutador guardar(Reclutador reclutador);
    void eliminarPorId(Long id);
}
