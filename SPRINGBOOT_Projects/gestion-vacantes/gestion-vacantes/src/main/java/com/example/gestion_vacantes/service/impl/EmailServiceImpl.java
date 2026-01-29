package com.example.gestion_vacantes.service.impl;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Usuario;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.EstadoSolicitud;
import com.example.gestion_vacantes.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementación del servicio de correo electrónico usando JavaMailSender.
 * Envía notificaciones por correo a usuarios del sistema.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.base-url}")
    private String baseUrl;

    @Override
    public void enviarCorreoVerificacion(Usuario usuario, String token) {
        try {
            String enlaceVerificacion = baseUrl + "/auth/verificar?token=" + token;

            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(usuario.getCorreo());
            helper.setSubject("Verificación de cuenta - Sistema de Gestión de Vacantes");

            String contenidoHtml = construirEmailVerificacion(usuario.getNombre(), enlaceVerificacion);
            helper.setText(contenidoHtml, true);

            mailSender.send(mensaje);
            log.info("Correo de verificación enviado a: {}", usuario.getCorreo());

        } catch (MessagingException e) {
            log.error("Error al enviar correo de verificación", e);
        }
    }

    @Override
    public void notificarNuevaSolicitud(Empleador empleador, Aspirante aspirante, Vacante vacante) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(empleador.getCorreo());
            helper.setSubject("Nueva solicitud para tu vacante: " + vacante.getTitulo());

            String contenidoHtml = construirEmailNuevaSolicitud(empleador.getNombre(), aspirante.getNombre(), vacante.getTitulo());
            helper.setText(contenidoHtml, true);

            mailSender.send(mensaje);
            log.info("Notificación de nueva solicitud enviada a: {}", empleador.getCorreo());

        } catch (MessagingException e) {
            log.error("Error al enviar notificación de nueva solicitud", e);
        }
    }

    @Override
    public void notificarEntrevista(Aspirante aspirante, Vacante vacante, String mensaje, LocalDateTime fechaEntrevista) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(aspirante.getCorreo());
            helper.setSubject("¡Tienes una entrevista programada! - " + vacante.getTitulo());

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            String fechaFormateada = fechaEntrevista.format(formatter);

            String contenidoHtml = construirEmailEntrevista(
                    aspirante.getNombre(),
                    vacante.getTitulo(),
                    vacante.getEmpleador().getEmpresa(),
                    fechaFormateada,
                    mensaje
            );
            helper.setText(contenidoHtml, true);

            mailSender.send(mimeMessage);
            log.info("Notificación de entrevista enviada a: {}", aspirante.getCorreo());

        } catch (MessagingException e) {
            log.error("Error al enviar notificación de entrevista", e);
        }
    }

    @Override
    public void notificarCambioEstadoSolicitud(Aspirante aspirante, Vacante vacante, EstadoSolicitud nuevoEstado) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(aspirante.getCorreo());
            helper.setSubject("Actualización de tu solicitud - " + vacante.getTitulo());

            String contenidoHtml = construirEmailCambioEstado(
                    aspirante.getNombre(),
                    vacante.getTitulo(),
                    nuevoEstado.getDisplayName()
            );
            helper.setText(contenidoHtml, true);

            mailSender.send(mensaje);
            log.info("Notificación de cambio de estado enviada a: {}", aspirante.getCorreo());

        } catch (MessagingException e) {
            log.error("Error al enviar notificación de cambio de estado", e);
        }
    }

    // Métodos auxiliares para construir los correos HTML

    private String construirEmailVerificacion(String nombreUsuario, String enlaceVerificacion) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
                ".header { background-color: #007bff; color: white; padding: 20px; text-align: center; }" +
                ".content { background-color: #f9f9f9; padding: 30px; }" +
                ".button { display: inline-block; padding: 12px 30px; background-color: #28a745; color: white; " +
                "text-decoration: none; border-radius: 5px; margin: 20px 0; }" +
                ".footer { text-align: center; padding: 20px; color: #666; font-size: 12px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>¡Bienvenido a nuestro Sistema!</h1>" +
                "</div>" +
                "<div class='content'>" +
                "<h2>Hola, " + nombreUsuario + "</h2>" +
                "<p>Gracias por registrarte en nuestro Sistema de Gestión de Vacantes.</p>" +
                "<p>Para activar tu cuenta, por favor haz clic en el siguiente botón:</p>" +
                "<div style='text-align: center;'>" +
                "<a href='" + enlaceVerificacion + "' class='button'>Verificar mi cuenta</a>" +
                "</div>" +
                "<p>Este enlace expirará en 24 horas.</p>" +
                "<p>Si no creaste esta cuenta, puedes ignorar este correo.</p>" +
                "</div>" +
                "<div class='footer'>" +
                "<p>© 2025 Sistema de Gestión de Vacantes. Todos los derechos reservados.</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }

    private String construirEmailNuevaSolicitud(String nombreEmpleador, String nombreAspirante, String tituloVacante) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
                ".header { background-color: #17a2b8; color: white; padding: 20px; text-align: center; }" +
                ".content { background-color: #f9f9f9; padding: 30px; }" +
                ".info-box { background-color: white; padding: 15px; border-left: 4px solid #17a2b8; margin: 15px 0; }" +
                ".footer { text-align: center; padding: 20px; color: #666; font-size: 12px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>Nueva Solicitud Recibida</h1>" +
                "</div>" +
                "<div class='content'>" +
                "<h2>Hola, " + nombreEmpleador + "</h2>" +
                "<p>Tienes una nueva solicitud para tu vacante.</p>" +
                "<div class='info-box'>" +
                "<p><strong>Vacante:</strong> " + tituloVacante + "</p>" +
                "<p><strong>Aspirante:</strong> " + nombreAspirante + "</p>" +
                "</div>" +
                "<p>Ingresa a tu panel para revisar el perfil del aspirante y su CV.</p>" +
                "</div>" +
                "<div class='footer'>" +
                "<p>© 2025 Sistema de Gestión de Vacantes</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }

    private String construirEmailEntrevista(String nombreAspirante, String tituloVacante,
                                            String nombreEmpresa, String fechaEntrevista, String mensaje) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
                ".header { background-color: #28a745; color: white; padding: 20px; text-align: center; }" +
                ".content { background-color: #f9f9f9; padding: 30px; }" +
                ".notification { background-color: #d4edda; border: 1px solid #c3e6cb; padding: 15px; " +
                "border-radius: 5px; margin: 20px 0; }" +
                ".info-box { background-color: white; padding: 15px; margin: 15px 0; border-left: 4px solid #28a745; }" +
                ".footer { text-align: center; padding: 20px; color: #666; font-size: 12px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>🎉 ¡Felicidades!</h1>" +
                "</div>" +
                "<div class='content'>" +
                "<h2>Hola, " + nombreAspirante + "</h2>" +
                "<div class='notification'>" +
                "<h3>Tienes una entrevista programada</h3>" +
                "</div>" +
                "<div class='info-box'>" +
                "<p><strong>Vacante:</strong> " + tituloVacante + "</p>" +
                "<p><strong>Empresa:</strong> " + nombreEmpresa + "</p>" +
                "<p><strong>Fecha y hora:</strong> " + fechaEntrevista + "</p>" +
                "</div>" +
                "<h3>Mensaje del empleador:</h3>" +
                "<p style='background-color: white; padding: 15px; border-radius: 5px;'>" + mensaje + "</p>" +
                "<p><strong>¡Mucha suerte en tu entrevista!</strong></p>" +
                "</div>" +
                "<div class='footer'>" +
                "<p>© 2025 Sistema de Gestión de Vacantes</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }

    private String construirEmailCambioEstado(String nombreAspirante, String tituloVacante, String nuevoEstado) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
                ".header { background-color: #6c757d; color: white; padding: 20px; text-align: center; }" +
                ".content { background-color: #f9f9f9; padding: 30px; }" +
                ".info-box { background-color: white; padding: 15px; margin: 15px 0; border-left: 4px solid #6c757d; }" +
                ".footer { text-align: center; padding: 20px; color: #666; font-size: 12px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>Actualización de Solicitud</h1>" +
                "</div>" +
                "<div class='content'>" +
                "<h2>Hola, " + nombreAspirante + "</h2>" +
                "<p>El estado de tu solicitud ha sido actualizado.</p>" +
                "<div class='info-box'>" +
                "<p><strong>Vacante:</strong> " + tituloVacante + "</p>" +
                "<p><strong>Nuevo estado:</strong> " + nuevoEstado + "</p>" +
                "</div>" +
                "<p>Ingresa a tu panel para ver más detalles.</p>" +
                "</div>" +
                "<div class='footer'>" +
                "<p>© 2025 Sistema de Gestión de Vacantes</p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }
}