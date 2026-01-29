package com.example.reclutadores_crud.controller;

import com.example.reclutadores_crud.entity.Reclutador;
import com.example.reclutadores_crud.service.ReclutadorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList; // Importante agregar esta línea
import java.util.List;

@Controller
@RequestMapping("/reclutadores")
public class ReclutadorController {

    @Autowired
    private ReclutadorService service;

    @GetMapping
    public String listar(Model model) {
        // --- CORRECCIÓN AQUÍ ---
        // Creamos una nueva ArrayList para asegurar que la lista sea modificable.
        List<Reclutador> reclutadores = new ArrayList<>(service.listarTodos());

        // --- INICIO: CÓDIGO DE DEMOSTRACIÓN ---
        if (reclutadores.isEmpty()) {
            Reclutador r1 = new Reclutador();
            r1.setId(1L);
            r1.setNombre("Ana García");
            r1.setEmpresa("Tech Solutions");
            r1.setEmail("ana.garcia@techsolutions.com");
            r1.setTelefono("5512345678");

            Reclutador r2 = new Reclutador();
            r2.setId(2L);
            r2.setNombre("Carlos Pérez");
            r2.setEmpresa("Innovate Corp");
            r2.setEmail("carlos.perez@innovate.com");
            r2.setTelefono("5587654321");

            reclutadores.add(r1);
            reclutadores.add(r2);
        }
        // --- FIN: CÓDIGO DE DEMOSTRACIÓN ---

        model.addAttribute("reclutadores", reclutadores);
        return "reclutadores/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("reclutador", new Reclutador());
        return "reclutadores/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Reclutador reclutador, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "reclutadores/formulario";
        }
        service.guardar(reclutador);
        return "redirect:/reclutadores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Reclutador reclutador = service.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de reclutador inválido:" + id));
        model.addAttribute("reclutador", reclutador);
        return "reclutadores/formulario";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id, @Valid @ModelAttribute Reclutador reclutador, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "reclutadores/formulario";
        }
        reclutador.setId(id);
        service.guardar(reclutador);
        return "redirect:/reclutadores";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/reclutadores";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Reclutador reclutador = service.obtenerPorId(id).orElseThrow(() -> new IllegalArgumentException("ID de reclutador inválido:" + id));
        model.addAttribute("reclutador", reclutador);
        return "reclutadores/detalle";
    }
}