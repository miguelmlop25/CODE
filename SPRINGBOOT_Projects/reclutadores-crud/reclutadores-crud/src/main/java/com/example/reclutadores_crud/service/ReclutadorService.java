package com.example.reclutadores_crud.service;

import com.example.reclutadores_crud.entity.Reclutador;
import java.util.List;
import java.util.Optional;

public interface ReclutadorService {
    List<Reclutador> listarTodos();
    Optional<Reclutador> obtenerPorId(Long id);
    Reclutador guardar(Reclutador reclutador);
    void eliminar(Long id);
}