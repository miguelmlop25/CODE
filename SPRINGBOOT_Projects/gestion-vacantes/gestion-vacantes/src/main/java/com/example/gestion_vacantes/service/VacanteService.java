package com.example.gestion_vacantes.service;


import com.example.gestion_vacantes.dto.VacanteDTO;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;

import java.util.List;

/**
 * Interface del servicio de vacantes.
 */
public interface VacanteService {

    Vacante crearVacante(VacanteDTO dto, Empleador empleador);

    Vacante actualizarVacante(Long id, VacanteDTO dto, Empleador empleador) throws Exception;

    void eliminarVacante(Long id, Empleador empleador) throws Exception;

    Vacante obtenerPorId(Long id);

    List<Vacante> obtenerVacantesEmpleador(Empleador empleador);

    List<Vacante> buscarVacantes(String ubicacion, TipoTrabajo tipoTrabajo, String palabraClave);

    List<Vacante> obtenerTodasPublicadas();
}