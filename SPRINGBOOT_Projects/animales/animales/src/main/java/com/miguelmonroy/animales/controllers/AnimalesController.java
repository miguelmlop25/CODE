package com.miguelmonroy.animales.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnimalesController {
    @GetMapping("/")
    public String index() {
        return "<h1>Mis animales favoritos - Miguel Monroy López</h1>";
    }

    @GetMapping("/perro")
    public String mostrarPerro() {
        return "<h1>Perro Firulais 🐶 </h1>";
    }

    @GetMapping("/gato")
    public String mostrarGato(){
        return "<h2>Gato Mixi 🐱</h2>";
    }

    @GetMapping("/raton")
    public String mostrarRaton(){
        return "<h2>Raton 🐁</h2>";
    }

    @GetMapping("/oso")
    public String mostrarOso(){
        return "<h2>Oso 🧸</h2>";
    }

    @GetMapping("/leon")
    public String mostrarLeon(){
        return "<h2>Leon 🦁</h2>";
    }

    @GetMapping("/tigre")
    public String mostrarTigre(){
        return "<h2>Tigre 🐯</h2>";
    }

    @GetMapping("/pollo")
    public String mostrarPollo(){
        return "<h2>Pollo 🐥</h2>";
    }

    @GetMapping("/buho")
    public String mostrarBuho(){
        return "<h2>Buho 🦉</h2>";
    }

    @GetMapping("/tortuga")
    public String mostrartortuga(){
        return "<h2>Tortuga 🐢</h2>";
    }

    @GetMapping("/jirafa")
    public String mostrarJirafa(){
        return "<h2>Jirafa 🦒</h2>";
    }

    @GetMapping("/elefante")
    public String mostrarElefante(){
        return "<h2>Elefante 🐘</h2>";
    }

    @GetMapping("/delfin")
    public String mostrarDelfin(){
        return "<h2>Delfin 🐬</h2>";
    }
}