package com.ico.paginas_web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
    @GetMapping("/")
    public String mostrarIndex(){
        return "index";
    }

    @GetMapping("/encabezados")
    public String encabezados() {
        return "encabezados";
    }

    @GetMapping("/carretera")
    public String carretera() {
        return "carretera";
    }
}