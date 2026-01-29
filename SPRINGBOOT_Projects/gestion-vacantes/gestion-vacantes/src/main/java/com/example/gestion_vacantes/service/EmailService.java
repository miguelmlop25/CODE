package com.example.gestion_vacantes.service;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Usuario;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.EstadoSolicitud;

import java.time.LocalDateTime;

/**
 * Interface del servicio de correo electrónico.
 */
public interface EmailService {

    void enviarCorreoVerificacion(Usuario usuario, String token);

    void notificarNuevaSolicitud(Empleador empleador, Aspirante aspirante, Vacante vacante);

    void notificarEntrevista(Aspirante aspirante, Vacante vacante, String mensaje, LocalDateTime fechaEntrevista);

    void notificarCambioEstadoSolicitud(Aspirante aspirante, Vacante vacante, EstadoSolicitud nuevoEstado);
}