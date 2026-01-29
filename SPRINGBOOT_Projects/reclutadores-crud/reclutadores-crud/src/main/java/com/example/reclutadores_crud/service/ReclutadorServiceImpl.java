package com.example.reclutadores_crud.service;


import com.example.reclutadores_crud.entity.Reclutador;
import com.example.reclutadores_crud.repository.ReclutadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReclutadorServiceImpl implements ReclutadorService {

    @Autowired
    private ReclutadorRepository repository;

    @Override
    public List<Reclutador> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Reclutador> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Reclutador guardar(Reclutador reclutador) {
        return repository.save(reclutador);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}