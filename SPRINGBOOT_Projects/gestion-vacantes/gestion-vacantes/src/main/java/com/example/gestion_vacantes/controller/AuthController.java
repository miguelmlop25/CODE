package com.example.gestion_vacantes.controller;


import com.example.gestion_vacantes.dto.RegistroAspiranteDTO;
import com.example.gestion_vacantes.dto.RegistroEmpleadorDTO;
import com.example.gestion_vacantes.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador para autenticación y registro de usuarios.
 */
@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UsuarioService usuarioService;

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @GetMapping("/registro/aspirante")
    public String mostrarRegistroAspirante(Model model) {
        model.addAttribute("aspirante", new RegistroAspiranteDTO());
        return "registro-aspirante";
    }

    @PostMapping("/registro/aspirante")
    public String registrarAspirante(@Valid @ModelAttribute("aspirante") RegistroAspiranteDTO dto,
                                     BindingResult result,
                                     RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "registro-aspirante";
        }

        try {
            usuarioService.registrarAspirante(dto);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Registro exitoso. Por favor verifica tu correo electrónico.");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/login";
        } catch (Exception e) {
            log.error("Error al registrar aspirante", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/registro/aspirante";
        }
    }

    @GetMapping("/registro/empleador")
    public String mostrarRegistroEmpleador(Model model) {
        model.addAttribute("empleador", new RegistroEmpleadorDTO());
        return "registro-empleador";
    }

    @PostMapping("/registro/empleador")
    public String registrarEmpleador(@Valid @ModelAttribute("empleador") RegistroEmpleadorDTO dto,
                                     BindingResult result,
                                     RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "registro-empleador";
        }

        try {
            usuarioService.registrarEmpleador(dto);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Registro exitoso. Por favor verifica tu correo electrónico.");
            redirectAttributes.addFlashAttribute("tipo", "success");
            return "redirect:/login";
        } catch (Exception e) {
            log.error("Error al registrar empleador", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/registro/empleador";
        }
    }

    @GetMapping("/verificar")
    public String verificarCorreo(@RequestParam("token") String token, Model model) {
        boolean verificado = usuarioService.verificarCorreo(token);

        if (verificado) {
            model.addAttribute("mensaje", "¡Tu cuenta ha sido verificada exitosamente!");
            model.addAttribute("tipo", "success");
        } else {
            model.addAttribute("mensaje", "El enlace de verificación es inválido o ha expirado.");
            model.addAttribute("tipo", "error");
        }

        return "verificacion-exitosa";
    }
}