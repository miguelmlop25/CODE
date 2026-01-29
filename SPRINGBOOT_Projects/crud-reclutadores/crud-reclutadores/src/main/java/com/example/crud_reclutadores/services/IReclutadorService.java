package com.example.crud_reclutadores.services;


import com.example.crud_reclutadores.models.Reclutador;
import java.util.List;
import java.util.Optional;

public interface IReclutadorService {
    List<Reclutador> listarTodos();
    Optional<Reclutador> buscarPorId(Long id);
    Reclutador guardar(Reclutador reclutador);
    void eliminar(Long id);
}