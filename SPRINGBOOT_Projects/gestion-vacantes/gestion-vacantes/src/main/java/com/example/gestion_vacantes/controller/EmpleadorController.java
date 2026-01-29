package com.example.gestion_vacantes.controller;


import com.example.gestion_vacantes.dto.VacanteDTO;
import com.example.gestion_vacantes.model.Empleador;
import com.example.gestion_vacantes.model.Solicitud;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.repository.EmpleadorRepository;
import com.example.gestion_vacantes.service.SolicitudService;
import com.example.gestion_vacantes.service.VacanteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controlador para las funcionalidades del empleador.
 */
@Controller
@RequestMapping("/empleador")
@RequiredArgsConstructor
@Slf4j
public class EmpleadorController {

    private final EmpleadorRepository empleadorRepository;
    private final VacanteService vacanteService;
    private final SolicitudService solicitudService;

    private Empleador obtenerEmpleadorActual(Authentication authentication) {
        String correo = authentication.getName();
        return empleadorRepository.findByCorreo(correo).orElse(null);
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        Empleador empleador = obtenerEmpleadorActual(authentication);
        List<Vacante> vacantes = vacanteService.obtenerVacantesEmpleador(empleador);

        model.addAttribute("empleador", empleador);
        model.addAttribute("vacantes", vacantes);
        model.addAttribute("totalVacantes", vacantes.size());

        return "empleador/dashboard";
    }

    @GetMapping("/vacante/nueva")
    public String mostrarFormularioNuevaVacante(Model model) {
        model.addAttribute("vacante", new VacanteDTO());
        return "empleador/publicar-vacante";
    }

    @PostMapping("/vacante/nueva")
    public String crearVacante(@Valid @ModelAttribute("vacante") VacanteDTO dto,
                               BindingResult result,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "empleador/publicar-vacante";
        }

        try {
            Empleador empleador = obtenerEmpleadorActual(authentication);
            vacanteService.crearVacante(dto, empleador);
            redirectAttributes.addFlashAttribute("mensaje", "Vacante publicada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/empleador/vacantes";
        } catch (Exception e) {
            log.error("Error al crear vacante", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/empleador/vacante/nueva";
        }
    }

    @GetMapping("/vacantes")
    public String listarVacantes(Model model, Authentication authentication) {
        Empleador empleador = obtenerEmpleadorActual(authentication);
        List<Vacante> vacantes = vacanteService.obtenerVacantesEmpleador(empleador);

        model.addAttribute("vacantes", vacantes);
        return "empleador/mis-vacantes";
    }

    @GetMapping("/vacante/{id}/editar")
    public String mostrarFormularioEditarVacante(@PathVariable Long id,
                                                 Model model,
                                                 Authentication authentication,
                                                 RedirectAttributes redirectAttributes) {
        Empleador empleador = obtenerEmpleadorActual(authentication);
        Vacante vacante = vacanteService.obtenerPorId(id);

        if (vacante == null || !vacante.getEmpleador().getId().equals(empleador.getId())) {
            redirectAttributes.addFlashAttribute("error", "Vacante no encontrada");
            return "redirect:/empleador/vacantes";
        }

        VacanteDTO dto = new VacanteDTO();
        dto.setId(vacante.getId());
        dto.setTitulo(vacante.getTitulo());
        dto.setDescripcion(vacante.getDescripcion());
        dto.setRequisitos(vacante.getRequisitos());
        dto.setUbicacion(vacante.getUbicacion());
        dto.setTipoTrabajo(vacante.getTipoTrabajo());
        dto.setSalario(vacante.getSalario());
        dto.setEstado(vacante.getEstado());

        model.addAttribute("vacante", dto);
        model.addAttribute("vacanteId", id);
        return "empleador/publicar-vacante";
    }

    @PostMapping("/vacante/{id}/editar")
    public String editarVacante(@PathVariable Long id,
                                @Valid @ModelAttribute("vacante") VacanteDTO dto,
                                BindingResult result,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "empleador/publicar-vacante";
        }

        try {
            Empleador empleador = obtenerEmpleadorActual(authentication);
            vacanteService.actualizarVacante(id, dto, empleador);
            redirectAttributes.addFlashAttribute("mensaje", "Vacante actualizada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/empleador/vacantes";
        } catch (Exception e) {
            log.error("Error al editar vacante", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/empleador/vacante/" + id + "/editar";
        }
    }

    @GetMapping("/vacante/{id}/aspirantes")
    public String verAspirantes(@PathVariable Long id,
                                Model model,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        Empleador empleador = obtenerEmpleadorActual(authentication);
        Vacante vacante = vacanteService.obtenerPorId(id);

        if (vacante == null || !vacante.getEmpleador().getId().equals(empleador.getId())) {
            redirectAttributes.addFlashAttribute("error", "Vacante no encontrada");
            return "redirect:/empleador/vacantes";
        }

        List<Solicitud> solicitudes = solicitudService.obtenerSolicitudesVacante(vacante);

        model.addAttribute("vacante", vacante);
        model.addAttribute("solicitudes", solicitudes);
        return "empleador/ver-aspirantes";
    }

    @PostMapping("/solicitud/{id}/programar-entrevista")
    public String programarEntrevista(@PathVariable Long id,
                                      @RequestParam("mensaje") String mensaje,
                                      @RequestParam("fechaEntrevista") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaEntrevista,
                                      Authentication authentication,
                                      RedirectAttributes redirectAttributes) {
        try {
            Empleador empleador = obtenerEmpleadorActual(authentication);
            solicitudService.programarEntrevista(id, mensaje, fechaEntrevista, empleador);
            redirectAttributes.addFlashAttribute("mensaje", "Entrevista programada y notificación enviada");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            log.error("Error al programar entrevista", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        Solicitud solicitud = solicitudService.obtenerPorId(id);
        return "redirect:/empleador/vacante/" + solicitud.getVacante().getId() + "/aspirantes";
    }

    @PostMapping("/solicitud/{id}/cambiar-estado")
    public String cambiarEstadoSolicitud(@PathVariable Long id,
                                         @RequestParam("estado") String estado,
                                         @RequestParam(value = "nota", required = false) String nota,
                                         Authentication authentication,
                                         RedirectAttributes redirectAttributes) {
        try {
            Empleador empleador = obtenerEmpleadorActual(authentication);
            solicitudService.cambiarEstadoSolicitud(id, estado, nota, empleador);
            redirectAttributes.addFlashAttribute("mensaje", "Estado actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            log.error("Error al cambiar estado", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        Solicitud solicitud = solicitudService.obtenerPorId(id);
        return "redirect:/empleador/vacante/" + solicitud.getVacante().getId() + "/aspirantes";
    }

    @PostMapping("/vacante/{id}/eliminar")
    public String eliminarVacante(@PathVariable Long id,
                                  Authentication authentication,
                                  RedirectAttributes redirectAttributes) {
        try {
            Empleador empleador = obtenerEmpleadorActual(authentication);
            vacanteService.eliminarVacante(id, empleador);
            redirectAttributes.addFlashAttribute("mensaje", "Vacante cerrada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            log.error("Error al eliminar vacante", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/empleador/vacantes";
    }
}

