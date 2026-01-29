package com.example.gestion_vacantes.service.impl;


import com.example.gestion_vacantes.dto.VacanteDTO;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.EstadoVacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;
import com.example.gestion_vacantes.repository.VacanteRepository;
import com.example.gestion_vacantes.service.VacanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación del servicio de vacantes.
 * Maneja todas las operaciones CRUD de vacantes.
 */
@Service
@RequiredArgsConstructor
public class VacanteServiceImpl implements VacanteService {

    private final VacanteRepository vacanteRepository;

    @Override
    @Transactional
    public Vacante crearVacante(VacanteDTO dto, Empleador empleador) {
        Vacante vacante = new Vacante();
        vacante.setEmpleador(empleador);
        vacante.setTitulo(dto.getTitulo());
        vacante.setDescripcion(dto.getDescripcion());
        vacante.setRequisitos(dto.getRequisitos());
        vacante.setUbicacion(dto.getUbicacion());
        vacante.setTipoTrabajo(dto.getTipoTrabajo());
        vacante.setSalario(dto.getSalario());
        vacante.setEstado(dto.getEstado() != null ? dto.getEstado() : EstadoVacante.PUBLICADA);

        return vacanteRepository.save(vacante);
    }

    @Override
    @Transactional
    public Vacante actualizarVacante(Long id, VacanteDTO dto, Empleador empleador) throws Exception {
        Vacante vacante = vacanteRepository.findById(id)
                .orElseThrow(() -> new Exception("Vacante no encontrada"));

        // Verificar que la vacante pertenece al empleador
        if (!vacante.getEmpleador().getId().equals(empleador.getId())) {
            throw new Exception("No tiene permisos para editar esta vacante");
        }

        vacante.setTitulo(dto.getTitulo());
        vacante.setDescripcion(dto.getDescripcion());
        vacante.setRequisitos(dto.getRequisitos());
        vacante.setUbicacion(dto.getUbicacion());
        vacante.setTipoTrabajo(dto.getTipoTrabajo());
        vacante.setSalario(dto.getSalario());
        if (dto.getEstado() != null) {
            vacante.setEstado(dto.getEstado());
        }

        return vacanteRepository.save(vacante);
    }

    @Override
    @Transactional
    public void eliminarVacante(Long id, Empleador empleador) throws Exception {
        Vacante vacante = vacanteRepository.findById(id)
                .orElseThrow(() -> new Exception("Vacante no encontrada"));

        // Verificar que la vacante pertenece al empleador
        if (!vacante.getEmpleador().getId().equals(empleador.getId())) {
            throw new Exception("No tiene permisos para eliminar esta vacante");
        }

        // En lugar de eliminar, cerrar la vacante
        vacante.setEstado(EstadoVacante.CERRADA);
        vacanteRepository.save(vacante);
    }

    @Override
    public Vacante obtenerPorId(Long id) {
        return vacanteRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vacante> obtenerVacantesEmpleador(Empleador empleador) {
        return vacanteRepository.findByEmpleador(empleador);
    }

    @Override
    public List<Vacante> buscarVacantes(String ubicacion, TipoTrabajo tipoTrabajo, String palabraClave) {
        return vacanteRepository.buscarVacantes(
                EstadoVacante.PUBLICADA,
                ubicacion,
                tipoTrabajo,
                palabraClave
        );
    }

    @Override
    public List<Vacante> obtenerTodasPublicadas() {
        return vacanteRepository.findByEstado(EstadoVacante.PUBLICADA);
    }
}