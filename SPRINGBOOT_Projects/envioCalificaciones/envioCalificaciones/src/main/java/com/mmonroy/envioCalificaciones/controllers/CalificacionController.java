package com.mmonroy.envioCalificaciones.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Controller
public class CalificacionController {
    @GetMapping("/calificacion")
    public String obtenerCalificacion(Model model) {
        // Crear una instancia de Calificacion
        Calificacion calificacion = new Calificacion("Miguel Monroy", "Programación II", 10.0);
        Calificacion calificacion2 = new Calificacion("Mario Sánchez", "Programación I", 9.5);
        Calificacion calificacion3 = new Calificacion("Heriberto Sánchez", "Robotica", 9.7);
        Calificacion calificacion4 = new Calificacion("Esteban Sánchez", "Sistemas Digitales", 9.0);
        model.addAttribute("calificacion", calificacion);
        model.addAttribute("calificacion2", calificacion2);
        model.addAttribute("calificacion3", calificacion3);
        model.addAttribute("calificacion4", calificacion4);
        return "calificacion";
    }

    @GetMapping("/calificacion2")
    public String obtenerCalificacion2(Model model) {
        // Crear una instancia de Calificacion
        Calificacion calificacion = new Calificacion("Gabriel García", "Robotica", 8.5);
        Calificacion calificacion2 = new Calificacion("Jesus Salvador", "Programación", 9.5);
        model.addAttribute("calificacion", calificacion);
        model.addAttribute("calificacion2", calificacion2);
        return "calificacion2";
    }

    @GetMapping("/calificacion3")
    public ModelAndView obtenerCalificacion3() {
        Map<String, Calificacion> model = new HashMap<String, Calificacion>();
        model.put("calif1", new Calificacion("Diego EStudillo", "Ciencia de datos", 8.5));
        model.put("calif2", new Calificacion("Miguel López", "Estadísticas I", 10.0));
        return new ModelAndView("calificacion3", model);
    }
}