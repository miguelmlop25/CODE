package com.example.reclutadores_v1.services;


import com.example.reclutadores_v1.models.Reclutador;
import com.example.reclutadores_v1.repositories.ReclutadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReclutadorServiceImpl implements ReclutadorService {

    @Autowired
    private ReclutadorRepository reclutadorRepository;

    @Override
    public List<Reclutador> listarTodos() {
        return reclutadorRepository.findAll();
    }

    @Override
    public Optional<Reclutador> obtenerPorId(Long id) {
        return reclutadorRepository.findById(id);
    }

    @Override
    public Reclutador guardar(Reclutador reclutador) {
        return reclutadorRepository.save(reclutador);
    }

    @Override
    public void eliminarPorId(Long id) {
        reclutadorRepository.deleteById(id);
    }
}