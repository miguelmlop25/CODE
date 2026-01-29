package com.example.gestion_vacantes.controller;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador principal para páginas públicas y redirecciones.
 */
@Controller
public class HomeController {

    // Este método manejará la página de login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }



    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/home")
    public String homeAlias() {
        return "index";
    }

    /**
     * Redirige al dashboard correspondiente según el rol del usuario.
     */
    @GetMapping("/default")
    public String defaultAfterLogin(Authentication authentication) {
        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_EMPLEADOR"))) {
            return "redirect:/empleador/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ASPIRANTE"))) {
            return "redirect:/aspirante/dashboard";
        }
        return "redirect:/";
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "error/acceso-denegado";
    }
}