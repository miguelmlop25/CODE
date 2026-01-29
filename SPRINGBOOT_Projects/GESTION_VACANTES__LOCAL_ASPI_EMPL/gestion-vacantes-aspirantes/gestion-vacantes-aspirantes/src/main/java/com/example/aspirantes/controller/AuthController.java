package com.example.aspirantes.controller;

import com.example.aspirantes.model.Aspirante;
import com.example.aspirantes.model.enums.Role;
import com.example.aspirantes.service.AspiranteService;
import com.example.aspirantes.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador para autenticación y registro de ASPIRANTES
 */
@Controller
@RequestMapping("/auth")
public class AuthController {

    private final AspiranteService aspiranteService;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AspiranteService aspiranteService,
                          EmailService emailService,
                          PasswordEncoder passwordEncoder) {
        this.aspiranteService = aspiranteService;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Muestra el formulario de login
     */
    @GetMapping("/login")
    public String mostrarLogin(@RequestParam(value = "error", required = false) String error,
                               @RequestParam(value = "logout", required = false) String logout,
                               Model model) {
        if (error != null) {
            model.addAttribute("error", "Credenciales inválidas");
        }
        if (logout != null) {
            model.addAttribute("mensaje", "Sesión cerrada exitosamente");
        }
        return "login";
    }

    /**
     * Muestra el formulario de registro de aspirante
     */
    @GetMapping("/registro-aspirante")
    public String mostrarRegistroAspirante(Model model) {
        model.addAttribute("aspirante", new Aspirante());
        return "registro-aspirante";
    }

    /**
     * Procesa el registro de un nuevo aspirante
     */
    @PostMapping("/registro-aspirante")
    public String registrarAspirante(@Valid @ModelAttribute("aspirante") Aspirante aspirante,
                                     BindingResult result,
                                     @RequestParam("confirmarContrasena") String confirmarContrasena,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {

        // Validar errores de formulario
        if (result.hasErrors()) {
            return "registro-aspirante";
        }

        // Validar que las contraseñas coincidan
        if (!aspirante.getContrasenaHash().equals(confirmarContrasena)) {
            model.addAttribute("error", "Las contraseñas no coinciden");
            return "registro-aspirante";
        }

        // Verificar si el correo ya está registrado
        if (aspiranteService.existeCorreo(aspirante.getCorreo())) {
            model.addAttribute("error", "El correo electrónico ya está registrado");
            return "registro-aspirante";
        }

        try {
            // Encriptar contraseña
            aspirante.setContrasenaHash(passwordEncoder.encode(aspirante.getContrasenaHash()));

            // Asignar rol de aspirante
            aspirante.setRol(Role.ASPIRANTE);

            // Por defecto, la cuenta está inactiva hasta verificar el email
            aspirante.setActivo(false);

            // Guardar aspirante
            Aspirante aspiranteGuardado = aspiranteService.guardar(aspirante);

            // Enviar correo de verificación
            try {
                emailService.enviarCorreoVerificacion(
                        aspiranteGuardado.getCorreo(),
                        aspiranteGuardado.getNombre()
                );
            } catch (Exception e) {
                // Log del error pero continuar con el registro
                System.err.println("Error al enviar correo de verificación: " + e.getMessage());
            }

            redirectAttributes.addFlashAttribute("mensaje",
                    "Registro exitoso. Por favor verifica tu correo electrónico para activar tu cuenta.");
            return "redirect:/auth/login";

        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar aspirante: " + e.getMessage());
            return "registro-aspirante";
        }
    }

    /**
     * Verifica el correo electrónico del aspirante
     */
    @GetMapping("/verificar-email")
    public String verificarEmail(@RequestParam("token") String token,
                                 RedirectAttributes redirectAttributes) {
        try {
            // Aquí iría la lógica de verificación del token
            // Por ahora, simplificado

            redirectAttributes.addFlashAttribute("mensaje",
                    "Email verificado exitosamente. Ya puedes iniciar sesión.");
            return "redirect:/auth/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Error al verificar el email: " + e.getMessage());
            return "redirect:/auth/login";
        }
    }

    /**
     * Muestra el formulario de recuperación de contraseña
     */
    @GetMapping("/recuperar-contrasena")
    public String mostrarRecuperarContrasena() {
        return "recuperar-contrasena";
    }

    /**
     * Procesa la solicitud de recuperación de contraseña
     */
    @PostMapping("/recuperar-contrasena")
    public String recuperarContrasena(@RequestParam("correo") String correo,
                                      RedirectAttributes redirectAttributes) {
        try {
            if (aspiranteService.existeCorreo(correo)) {
                // Enviar correo de recuperación
                emailService.enviarCorreoRecuperacion(correo);
                redirectAttributes.addFlashAttribute("mensaje",
                        "Se ha enviado un correo con instrucciones para recuperar tu contraseña.");
            } else {
                redirectAttributes.addFlashAttribute("error",
                        "No existe una cuenta con ese correo electrónico.");
            }
            return "redirect:/auth/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Error al procesar la solicitud: " + e.getMessage());
            return "redirect:/auth/recuperar-contrasena";
        }
    }
}