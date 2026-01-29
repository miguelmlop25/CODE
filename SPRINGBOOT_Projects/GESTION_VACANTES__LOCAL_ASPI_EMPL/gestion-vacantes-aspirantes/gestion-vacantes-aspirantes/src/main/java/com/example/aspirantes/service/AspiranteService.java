package com.example.aspirantes.service;

import com.example.aspirantes.model.Aspirante;
import com.example.aspirantes.repository.AspiranteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AspiranteService {

    private final AspiranteRepository aspiranteRepository;

    public AspiranteService(AspiranteRepository aspiranteRepository) {
        this.aspiranteRepository = aspiranteRepository;
    }

    /**
     * Guarda un aspirante
     */
    public Aspirante guardar(Aspirante aspirante) {
        return aspiranteRepository.save(aspirante);
    }

    /**
     * Busca un aspirante por ID
     */
    public Optional<Aspirante> buscarPorId(Long id) {
        return aspiranteRepository.findById(id);
    }

    /**
     * Busca un aspirante por correo
     */
    public Optional<Aspirante> buscarPorCorreo(String correo) {
        return aspiranteRepository.findByCorreo(correo);
    }

    /**
     * Verifica si existe un correo
     */
    public boolean existeCorreo(String correo) {
        return aspiranteRepository.findByCorreo(correo).isPresent();
    }

    /**
     * Lista todos los aspirantes
     */
    public List<Aspirante> listarTodos() {
        return aspiranteRepository.findAll();
    }

    /**
     * Lista aspirantes activos
     */
    public List<Aspirante> listarActivos() {
        return aspiranteRepository.findByActivoTrue();
    }

    /**
     * Actualiza un aspirante
     */
    public Aspirante actualizar(Aspirante aspirante) {
        if (!aspiranteRepository.existsById(aspirante.getId())) {
            throw new RuntimeException("Aspirante no encontrado");
        }
        return aspiranteRepository.save(aspirante);
    }

    /**
     * Actualiza las habilidades de un aspirante
     * MÉTODO AGREGADO - NECESARIO PARA AspiranteController.actualizarPerfil()
     */
    public Aspirante actualizarHabilidades(Long aspiranteId, String habilidades) {
        Aspirante aspirante = aspiranteRepository.findById(aspiranteId)
                .orElseThrow(() -> new RuntimeException("Aspirante no encontrado"));

        aspirante.setHabilidades(habilidades);
        return aspiranteRepository.save(aspirante);
    }

    /**
     * Elimina un aspirante (soft delete)
     */
    public void eliminar(Long id) {
        Aspirante aspirante = aspiranteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aspirante no encontrado"));
        aspirante.setActivo(false);
        aspiranteRepository.save(aspirante);
    }

    /**
     * Activa un aspirante
     */
    public void activar(Long id) {
        Aspirante aspirante = aspiranteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aspirante no encontrado"));
        aspirante.setActivo(true);
        aspiranteRepository.save(aspirante);
    }
}