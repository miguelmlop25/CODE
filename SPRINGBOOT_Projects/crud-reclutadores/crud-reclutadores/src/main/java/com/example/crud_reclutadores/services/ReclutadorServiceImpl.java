package com.example.crud_reclutadores.services;


import com.example.crud_reclutadores.models.Reclutador;
import com.example.crud_reclutadores.repositories.ReclutadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReclutadorServiceImpl implements IReclutadorService {

    @Autowired
    private ReclutadorRepository reclutadorRepository;

    @Override
    public List<Reclutador> listarTodos() {
        return reclutadorRepository.findAll();
    }

    @Override
    public Optional<Reclutador> buscarPorId(Long id) {
        return reclutadorRepository.findById(id);
    }

    @Override
    public Reclutador guardar(Reclutador reclutador) {
        return reclutadorRepository.save(reclutador);
    }

    @Override
    public void eliminar(Long id) {
        reclutadorRepository.deleteById(id);
    }
}