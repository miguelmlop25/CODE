package com.example.compra_alimentos.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ClientesController {
    @GetMapping(value = "/mostrar_clientes")
    public String mostrarClientes(Model model) {
        return "mostrar_clientes";
    }

    @GetMapping(value = "/")
    public String mostrarIndex(Model model) {
        return "index";
    }
}