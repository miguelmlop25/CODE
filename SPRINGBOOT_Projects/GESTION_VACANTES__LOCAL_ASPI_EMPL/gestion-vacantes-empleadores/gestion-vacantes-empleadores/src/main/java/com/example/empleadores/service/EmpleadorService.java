package com.example.empleadores.service;

import com.example.empleadores.model.Empleador;
import com.example.empleadores.repository.EmpleadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmpleadorService {

    private final EmpleadorRepository empleadorRepository;

    public EmpleadorService(EmpleadorRepository empleadorRepository) {
        this.empleadorRepository = empleadorRepository;
    }

    /**
     * Guarda un empleador
     */
    public Empleador guardar(Empleador empleador) {
        return empleadorRepository.save(empleador);
    }

    /**
     * Busca un empleador por ID
     */
    public Optional<Empleador> buscarPorId(Long id) {
        return empleadorRepository.findById(id);
    }

    /**
     * Busca un empleador por correo
     */
    public Optional<Empleador> buscarPorCorreo(String correo) {
        return empleadorRepository.findByCorreo(correo);
    }

    /**
     * Verifica si existe un correo
     */
    public boolean existeCorreo(String correo) {
        return empleadorRepository.findByCorreo(correo).isPresent();
    }

    /**
     * Lista todos los empleadores
     */
    public List<Empleador> listarTodos() {
        return empleadorRepository.findAll();
    }

    /**
     * Lista empleadores activos
     */
    public List<Empleador> listarActivos() {
        return empleadorRepository.findByActivoTrue();
    }

    /**
     * Actualiza un empleador
     */
    public Empleador actualizar(Empleador empleador) {
        if (!empleadorRepository.existsById(empleador.getId())) {
            throw new RuntimeException("Empleador no encontrado");
        }
        return empleadorRepository.save(empleador);
    }

    /**
     * Elimina un empleador (soft delete)
     */
    public void eliminar(Long id) {
        Empleador empleador = empleadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleador no encontrado"));
        empleador.setActivo(false);
        empleadorRepository.save(empleador);
    }

    /**
     * Activa un empleador
     */
    public void activar(Long id) {
        Empleador empleador = empleadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleador no encontrado"));
        empleador.setActivo(true);
        empleadorRepository.save(empleador);
    }
}