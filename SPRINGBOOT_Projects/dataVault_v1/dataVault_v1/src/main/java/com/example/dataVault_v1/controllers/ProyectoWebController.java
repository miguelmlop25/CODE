package com.example.dataVault_v1.controllers;

import com.example.dataVault_v1.models.Proyecto;
import com.example.dataVault_v1.services.IProyectoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/proyectos")
public class ProyectoWebController {

    private final IProyectoService proyectoService;

    public ProyectoWebController(IProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("proyectos", proyectoService.listarTodos());
        return "lista-proyectos";
    }

    // FORMULARIO NUEVO
    @GetMapping("/nuevo")
    public String mostrarFormNuevo(Model model) {
        model.addAttribute("proyecto", new Proyecto());
        return "formulario-proyecto";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("proyecto") Proyecto proyecto,
                          BindingResult result,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "formulario-proyecto";
        }
        proyectoService.guardar(proyecto);
        flash.addFlashAttribute("exito", "Proyecto guardado correctamente");
        return "redirect:/proyectos";
    }

    // FORMULARIO EDITAR
    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Optional<Proyecto> opt = proyectoService.buscarPorId(id);
        if (opt.isEmpty()) {
            flash.addFlashAttribute("error", "El proyecto con id " + id + " no existe");
            return "redirect:/proyectos";
        }
        model.addAttribute("proyecto", opt.get());
        return "formulario-proyecto";
    }

    // ACTUALIZAR
    @PostMapping("/editar/{id}")
    public String editar(@PathVariable Long id,
                         @Valid @ModelAttribute("proyecto") Proyecto proyecto,
                         BindingResult result,
                         RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "formulario-proyecto";
        }
        proyecto.setId(id);
        return proyectoService.editar(id, proyecto)
                .map(pActualizado -> {
                    flash.addFlashAttribute("exito", "Proyecto actualizado");
                    return "redirect:/proyectos";
                })
                .orElseGet(() -> {
                    result.reject("notFound", "El proyecto que intentas editar no existe");
                    return "formulario-proyecto";
                });
    }

    // ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        Optional<Proyecto> opt = proyectoService.buscarPorId(id);
        if (opt.isEmpty()) {
            flash.addFlashAttribute("error", "El proyecto con id " + id + " no existe");
            return "redirect:/proyectos";
        }
        proyectoService.eliminar(id);
        flash.addFlashAttribute("exito", "Proyecto eliminado");
        return "redirect:/proyectos";
    }
}
