package com.example.crud_reclutadores.controllers;


import com.example.crud_reclutadores.models.Reclutador;
import com.example.crud_reclutadores.services.IReclutadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reclutadores")
public class ReclutadorController {

    @Autowired
    private IReclutadorService reclutadorService;

    @GetMapping("") // Ruta para listar [cite: 11]
    public String listar(Model model) {
        model.addAttribute("reclutadores", reclutadorService.listarTodos());
        return "reclutadores/lista"; // templates/reclutadores/lista.html
    }

    @GetMapping("/nuevo") // Ruta para mostrar formulario de alta [cite: 12]
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("reclutador", new Reclutador());
        return "reclutadores/formulario"; // templates/reclutadores/formulario.html
    }

    @PostMapping("/guardar") // Ruta para procesar el alta [cite: 13]
    public String guardar(@Valid @ModelAttribute("reclutador") Reclutador reclutador, BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "reclutadores/formulario"; // Si hay errores, regresa al formulario [cite: 13]
        }
        reclutadorService.guardar(reclutador);
        flash.addFlashAttribute("exito", "Reclutador guardado con éxito.");
        return "redirect:/reclutadores";
    }

    @GetMapping("/editar/{id}") // Ruta para mostrar formulario de edición [cite: 14]
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return reclutadorService.buscarPorId(id)
                .map(reclutador -> {
                    model.addAttribute("reclutador", reclutador);
                    return "reclutadores/formulario";
                })
                .orElseGet(() -> {
                    flash.addFlashAttribute("error", "El reclutador no existe.");
                    return "redirect:/reclutadores";
                });
    }

    @PostMapping("/editar/{id}") // Ruta para procesar la edición [cite: 15]
    public String editar(@PathVariable Long id, @Valid @ModelAttribute("reclutador") Reclutador reclutador, BindingResult result, RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "reclutadores/formulario";
        }
        reclutador.setId(id); // Asegurarse de que el ID es el correcto
        reclutadorService.guardar(reclutador);
        flash.addFlashAttribute("exito", "Reclutador actualizado con éxito.");
        return "redirect:/reclutadores";
    }

    @PostMapping("/eliminar/{id}") // Ruta para eliminar [cite: 16]
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        reclutadorService.eliminar(id);
        flash.addFlashAttribute("exito", "Reclutador eliminado con éxito.");
        return "redirect:/reclutadores";
    }
}