package com.example.gestion_vacantes.controller;


import com.example.gestion_vacantes.model.Aspirante;
import com.example.gestion_vacantes.model.Solicitud;
import com.example.gestion_vacantes.model.Vacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;
import com.example.gestion_vacantes.repository.AspiranteRepository;
import com.example.gestion_vacantes.service.FileStorageService;
import com.example.gestion_vacantes.service.SolicitudService;
import com.example.gestion_vacantes.service.VacanteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controlador para las funcionalidades del aspirante.
 */
@Controller
@RequestMapping("/aspirante")
@RequiredArgsConstructor
@Slf4j
public class AspiranteController {

    private final AspiranteRepository aspiranteRepository;
    private final VacanteService vacanteService;
    private final SolicitudService solicitudService;
    private final FileStorageService fileStorageService;

    private Aspirante obtenerAspiranteActual(Authentication authentication) {
        String correo = authentication.getName();
        return aspiranteRepository.findByCorreo(correo).orElse(null);
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        Aspirante aspirante = obtenerAspiranteActual(authentication);
        List<Solicitud> solicitudes = solicitudService.obtenerSolicitudesAspirante(aspirante);
        long notificaciones = solicitudService.contarNotificacionesPendientes(aspirante);

        model.addAttribute("aspirante", aspirante);
        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("totalSolicitudes", solicitudes.size());
        model.addAttribute("notificaciones", notificaciones);

        return "aspirante/dashboard";
    }

    @GetMapping("/vacantes")
    public String buscarVacantes(@RequestParam(required = false) String ubicacion,
                                 @RequestParam(required = false) TipoTrabajo tipoTrabajo,
                                 @RequestParam(required = false) String palabraClave,
                                 Model model) {
        List<Vacante> vacantes;

        if (ubicacion != null || tipoTrabajo != null || palabraClave != null) {
            vacantes = vacanteService.buscarVacantes(ubicacion, tipoTrabajo, palabraClave);
        } else {
            vacantes = vacanteService.obtenerTodasPublicadas();
        }

        model.addAttribute("vacantes", vacantes);
        model.addAttribute("ubicacionFiltro", ubicacion);
        model.addAttribute("tipoTrabajoFiltro", tipoTrabajo);
        model.addAttribute("palabraClaveFiltro", palabraClave);
        model.addAttribute("tiposTrabajo", TipoTrabajo.values());

        return "aspirante/buscar-vacantes";
    }

    @GetMapping("/vacante/{id}")
    public String verDetalleVacante(@PathVariable Long id,
                                    Model model,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        Vacante vacante = vacanteService.obtenerPorId(id);

        if (vacante == null) {
            redirectAttributes.addFlashAttribute("error", "Vacante no encontrada");
            return "redirect:/aspirante/vacantes";
        }

        Aspirante aspirante = obtenerAspiranteActual(authentication);
        Solicitud solicitudExistente = solicitudService.obtenerSolicitudesAspirante(aspirante)
                .stream()
                .filter(s -> s.getVacante().getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("vacante", vacante);
        model.addAttribute("yaAplico", solicitudExistente != null);
        model.addAttribute("solicitud", solicitudExistente);

        return "aspirante/detalle-vacante";
    }

    @PostMapping("/vacante/{id}/aplicar")
    public String aplicarVacante(@PathVariable Long id,
                                 @RequestParam("cv") MultipartFile cv,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            Aspirante aspirante = obtenerAspiranteActual(authentication);
            solicitudService.crearSolicitud(id, aspirante, cv);
            redirectAttributes.addFlashAttribute("mensaje", "Solicitud enviada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/aspirante/solicitudes";
        } catch (Exception e) {
            log.error("Error al aplicar a vacante", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/aspirante/vacante/" + id;
        }
    }

    @GetMapping("/solicitudes")
    public String verSolicitudes(Model model, Authentication authentication) {
        Aspirante aspirante = obtenerAspiranteActual(authentication);
        List<Solicitud> solicitudes = solicitudService.obtenerSolicitudesAspirante(aspirante);

        model.addAttribute("solicitudes", solicitudes);

        return "aspirante/mis-solicitudes";
    }

    @GetMapping("/perfil")
    public String verPerfil(Model model, Authentication authentication) {
        Aspirante aspirante = obtenerAspiranteActual(authentication);
        model.addAttribute("aspirante", aspirante);
        return "aspirante/perfil";
    }

    @PostMapping("/perfil/actualizar")
    public String actualizarPerfil(@RequestParam("habilidades") String habilidades,
                                   Authentication authentication,
                                   RedirectAttributes redirectAttributes) {
        try {
            Aspirante aspirante = obtenerAspiranteActual(authentication);
            aspirante.setHabilidades(habilidades);
            aspiranteRepository.save(aspirante);
            redirectAttributes.addFlashAttribute("mensaje", "Perfil actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            log.error("Error al actualizar perfil", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/aspirante/perfil";
    }
}