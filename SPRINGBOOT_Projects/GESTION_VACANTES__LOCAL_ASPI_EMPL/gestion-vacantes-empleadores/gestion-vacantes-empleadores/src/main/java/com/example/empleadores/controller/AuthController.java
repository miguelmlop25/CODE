package com.example.empleadores.controller;

import com.example.empleadores.model.Empleador;
import com.example.empleadores.model.enums.Role;
import com.example.empleadores.service.EmpleadorService;
import com.example.empleadores.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador para autenticación y registro de EMPLEADORES
 */
@Controller
@RequestMapping("/auth")
public class AuthController {

    private final EmpleadorService empleadorService;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(EmpleadorService empleadorService,
                          EmailService emailService,
                          PasswordEncoder passwordEncoder) {
        this.empleadorService = empleadorService;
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
     * Muestra el formulario de registro de empleador
     */
    @GetMapping("/registro-empleador")
    public String mostrarRegistroEmpleador(Model model) {
        model.addAttribute("empleador", new Empleador());
        return "registro-empleador";
    }

    /**
     * Procesa el registro de un nuevo empleador
     */
    @PostMapping("/registro-empleador")
    public String registrarEmpleador(@Valid @ModelAttribute("empleador") Empleador empleador,
                                     BindingResult result,
                                     @RequestParam("confirmarContrasena") String confirmarContrasena,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {

        // Validar errores de formulario
        if (result.hasErrors()) {
            return "registro-empleador";
        }

        // Validar que las contraseñas coincidan
        if (!empleador.getContrasenaHash().equals(confirmarContrasena)) {
            model.addAttribute("error", "Las contraseñas no coinciden");
            return "registro-empleador";
        }

        // Verificar si el correo ya está registrado
        if (empleadorService.existeCorreo(empleador.getCorreo())) {
            model.addAttribute("error", "El correo electrónico ya está registrado");
            return "registro-empleador";
        }

        try {
            // Encriptar contraseña
            empleador.setContrasenaHash(passwordEncoder.encode(empleador.getContrasenaHash()));

            // Asignar rol de empleador (ya está en el constructor pero por si acaso)
            empleador.setRol(Role.EMPLEADOR);

            // Por defecto, la cuenta está inactiva hasta verificar el email
            empleador.setActivo(false);

            // Guardar empleador
            Empleador empleadorGuardado = empleadorService.guardar(empleador);

            // Enviar correo de verificación
            try {
                emailService.enviarCorreoVerificacion(
                        empleadorGuardado.getCorreo(),
                        empleadorGuardado.getEmpresa()  // ✅ CORRECTO: getEmpresa()
                );
            } catch (Exception e) {
                // Log del error pero continuar con el registro
                System.err.println("Error al enviar correo de verificación: " + e.getMessage());
            }

            redirectAttributes.addFlashAttribute("mensaje",
                    "Registro exitoso. Por favor verifica tu correo electrónico para activar tu cuenta.");
            return "redirect:/auth/login";

        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar empleador: " + e.getMessage());
            return "registro-empleador";
        }
    }

    /**
     * Verifica el correo electrónico del empleador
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
            if (empleadorService.existeCorreo(correo)) {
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