package com.example.gestion_vacantes.service.impl;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Solicitud;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.EstadoSolicitud;
import com.example.gestion_vacantes.repository.SolicitudRepository;
import com.example.gestion_vacantes.repository.VacanteRepository;
import com.example.gestion_vacantes.service.EmailService;
import com.example.gestion_vacantes.service.FileStorageService;
import com.example.gestion_vacantes.service.SolicitudService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementación del servicio de solicitudes.
 * Maneja las postulaciones de aspirantes a vacantes.
 */
@Service
@RequiredArgsConstructor
public class SolicitudServiceImpl implements SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final VacanteRepository vacanteRepository;
    private final FileStorageService fileStorageService;
    private final EmailService emailService;

    @Override
    @Transactional
    public Solicitud crearSolicitud(Long vacanteId, Aspirante aspirante, MultipartFile cv) throws Exception {
        // Verificar que la vacante existe
        Vacante vacante = vacanteRepository.findById(vacanteId)
                .orElseThrow(() -> new Exception("Vacante no encontrada"));

        // Verificar que no haya aplicado antes
        if (solicitudRepository.existsByAspiranteAndVacante(aspirante, vacante)) {
            throw new Exception("Ya has aplicado a esta vacante");
        }

        // Guardar el CV
        String nombreArchivo = fileStorageService.guardarArchivo(cv, "cv_" + aspirante.getId() + "_" + vacanteId);

        // Crear la solicitud
        Solicitud solicitud = new Solicitud();
        solicitud.setAspirante(aspirante);
        solicitud.setVacante(vacante);
        solicitud.setEstado(EstadoSolicitud.PENDIENTE);
        solicitud.setCvAdjunto(nombreArchivo);
        solicitud.setActiva(true);

        solicitud = solicitudRepository.save(solicitud);

        // Notificar al empleador
        emailService.notificarNuevaSolicitud(vacante.getEmpleador(), aspirante, vacante);

        return solicitud;
    }

    @Override
    public List<Solicitud> obtenerSolicitudesAspirante(Aspirante aspirante) {
        return solicitudRepository.findByAspirante(aspirante);
    }

    @Override
    public List<Solicitud> obtenerSolicitudesVacante(Vacante vacante) {
        return solicitudRepository.findByVacante(vacante);
    }

    @Override
    public Solicitud obtenerPorId(Long id) {
        return solicitudRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void programarEntrevista(Long solicitudId, String mensaje, LocalDateTime fechaEntrevista, Empleador empleador) throws Exception {
        Solicitud solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new Exception("Solicitud no encontrada"));

        // Verificar permisos
        if (!solicitud.getVacante().getEmpleador().getId().equals(empleador.getId())) {
            throw new Exception("No tiene permisos para realizar esta acción");
        }

        solicitud.setMensajeEntrevista(mensaje);
        solicitud.setFechaEntrevista(fechaEntrevista);
        solicitud.setEstado(EstadoSolicitud.REVISADA);

        solicitudRepository.save(solicitud);

        // Enviar notificación al aspirante
        emailService.notificarEntrevista(solicitud.getAspirante(), solicitud.getVacante(), mensaje, fechaEntrevista);
    }

    @Override
    @Transactional
    public void cambiarEstadoSolicitud(Long solicitudId, String nuevoEstado, String nota, Empleador empleador) throws Exception {
        Solicitud solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new Exception("Solicitud no encontrada"));

        // Verificar permisos
        if (!solicitud.getVacante().getEmpleador().getId().equals(empleador.getId())) {
            throw new Exception("No tiene permisos para realizar esta acción");
        }

        EstadoSolicitud estado = EstadoSolicitud.valueOf(nuevoEstado);
        solicitud.setEstado(estado);
        solicitud.setNotaReclutador(nota);

        solicitudRepository.save(solicitud);

        // Notificar al aspirante sobre el cambio de estado
        emailService.notificarCambioEstadoSolicitud(solicitud.getAspirante(), solicitud.getVacante(), estado);
    }

    @Override
    public long contarNotificacionesPendientes(Aspirante aspirante) {
        return solicitudRepository.countEntrevistasPendientes(aspirante);
    }
}