package com.example.gestion_vacantes.service;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Solicitud;
import com.example.gestion_vacantes.model.Vacante;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Interface del servicio de solicitudes.
 */
public interface SolicitudService {

    Solicitud crearSolicitud(Long vacanteId, Aspirante aspirante, MultipartFile cv) throws Exception;

    List<Solicitud> obtenerSolicitudesAspirante(Aspirante aspirante);

    List<Solicitud> obtenerSolicitudesVacante(Vacante vacante);

    Solicitud obtenerPorId(Long id);

    void programarEntrevista(Long solicitudId, String mensaje, LocalDateTime fechaEntrevista, Empleador empleador) throws Exception;

    void cambiarEstadoSolicitud(Long solicitudId, String nuevoEstado, String nota, Empleador empleador) throws Exception;

    long contarNotificacionesPendientes(Aspirante aspirante);
}