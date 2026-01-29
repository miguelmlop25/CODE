package com.example.reclutadores_v1.controllers;


import com.example.reclutadores_v1.models.Reclutador;
import com.example.reclutadores_v1.services.ReclutadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/reclutadores") // Ruta base para todo el controlador
public class ReclutadorController {

    @Autowired
    private ReclutadorService reclutadorService;

    // GET /reclutadores -> Muestra la lista
    @GetMapping
    public String listarReclutadores(Model model) {
        model.addAttribute("reclutadores", reclutadorService.listarTodos());
        return "reclutadores/lista"; // Devuelve el nombre del template
    }

    // GET /reclutadores/nuevo -> Muestra el formulario para crear
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("reclutador", new Reclutador());
        model.addAttribute("pageTitle", "Nuevo Reclutador");
        return "reclutadores/formulario";
    }

    // POST /reclutadores/guardar -> Procesa el alta de un reclutador
    @PostMapping("/guardar")
    public String guardarReclutador(@Valid @ModelAttribute("reclutador") Reclutador reclutador,
                                    BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", reclutador.getId() == null ? "Nuevo Reclutador" : "Editar Reclutador");
            return "reclutadores/formulario"; // Si hay errores, regresa al formulario [cite: 13, 15]
        }
        reclutadorService.guardar(reclutador);
        redirectAttributes.addFlashAttribute("mensaje", "Reclutador guardado exitosamente.");
        return "redirect:/reclutadores"; // Redirige a la lista
    }

    // GET /reclutadores/editar/{id} -> Muestra el formulario para editar
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Reclutador> reclutador = reclutadorService.obtenerPorId(id);
        if (reclutador.isPresent()) {
            model.addAttribute("reclutador", reclutador.get());
            model.addAttribute("pageTitle", "Editar Reclutador");
            return "reclutadores/formulario";
        }
        redirectAttributes.addFlashAttribute("error", "Reclutador no encontrado.");
        return "redirect:/reclutadores";
    }

    // POST /reclutadores/eliminar/{id} -> Elimina un reclutador
    @PostMapping("/eliminar/{id}")
    public String eliminarReclutador(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reclutadorService.eliminarPorId(id);
        redirectAttributes.addFlashAttribute("mensaje", "Reclutador eliminado exitosamente.");
        return "redirect:/reclutadores"; // Redirige a la lista [cite: 16]
    }
}