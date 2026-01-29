package com.miguelmonroy.refacciones.controllers;

import com.miguelmonroy.refacciones.models.Refaccion;
import com.miguelmonroy.refacciones.service.IRefaccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/automoviles")
public class RefaccionController {

    private final IRefaccionService refaccionService;

    public RefaccionController(IRefaccionService refaccionService) {
        this.refaccionService = refaccionService;
    }

    @GetMapping("/refacciones")
    public String listarRefacciones(Model model) {
        List<Refaccion> refacciones = refaccionService.buscarTodas();
        model.addAttribute("refacciones", refacciones);
        return "refacciones_lista";
    }

    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable("id") int idRefaccion, Model model) {
        Refaccion refaccion = refaccionService.buscarPorId(idRefaccion);
        model.addAttribute("refaccion", refaccion);
        return "detalle";
    }

    @GetMapping("/delete")
    public String eliminar(@RequestParam("id") int idRefaccion, Model model){
        System.out.println("Borrando refacción con id: " + idRefaccion);
        model.addAttribute("idRefaccion", idRefaccion);
        return "borrar";
    }

    @GetMapping("/crear")
    public String crear(Model model) {
        return "formRefaccionaria";
    }

    @GetMapping("/formBuscarCategoria")
    public String formBuscarCategoria() {
        return "buscarCategoria";
    }

    @GetMapping("/buscarCategoria")
    public String buscarPorCategoria(@RequestParam("categoria") String categoria, Model model) {
        List<Refaccion> filtradas = refaccionService.findByCategoria(categoria);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @GetMapping("/formBuscarAnio")
    public String formBuscarAnio() {
        return "buscarAnio";
    }

    @GetMapping("/buscarAnio")
    public String buscarPorAnio(@RequestParam("anio") int anio, Model model) {
        List<Refaccion> filtradas = refaccionService.findByAnio(anio);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @GetMapping("/formPromedioCategoria")
    public String formPromedioCategoria() {
        return "promedioCategoria";
    }

    @GetMapping("/promedioCategoria")
    public String promedioPorCategoria(@RequestParam("categoria") String categoria, Model model) {
        double promedio = refaccionService.getAveragePriceByCategoria(categoria);
        model.addAttribute("promedio", promedio);
        return "promedioResultado";
    }

    @GetMapping("/formBuscarCategoriaRango")
    public String formBuscarCategoriaRango() {
        return "buscarCategoriaRango";
    }

    @GetMapping("/buscarCategoriaRango")
    public String buscarPorCategoriaYRango(@RequestParam("categoria") String categoria,
                                           @RequestParam("inicio") int inicio,
                                           @RequestParam("fin") int fin,
                                           Model model) {
        List<Refaccion> filtradas = refaccionService.findByCategoriaAndAnioBetween(categoria, inicio, fin);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @GetMapping("/formBuscarPrecioMayor")
    public String formBuscarPrecioMayor() {
        return "buscarPrecioMayor";
    }

    @GetMapping("/buscarPrecioMayor")
    public String buscarPorPrecioMayor(@RequestParam("precio") float precio, Model model) {
        List<Refaccion> filtradas = refaccionService.findByPrecioGreaterThan(precio);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @GetMapping("/formBuscarNombreContiene")
    public String formBuscarNombreContiene() {
        return "buscarNombreContiene";
    }

    @GetMapping("/buscarNombre")
    public String buscarPorNombreContiene(@RequestParam("palabra") String palabra, Model model) {
        List<Refaccion> filtradas = refaccionService.findByNombreContainingIgnoreCase(palabra);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @GetMapping("/ordenarPorAnio")
    public String ordenarPorAnio(Model model) {
        List<Refaccion> refacciones = refaccionService.findAllSortedByAnioAsc();
        model.addAttribute("refacciones", refacciones);
        return "resultado";
    }

    @GetMapping("/formBuscarNombreExacto")
    public String formBuscarNombreExacto() {
        return "buscarNombreExacto";
    }

    @GetMapping("/buscarNombreExacto")
    public String buscarPorNombreExacto(@RequestParam("nombre") String nombre, Model model) {
        List<Refaccion> filtradas = refaccionService.findByNombreExacto(nombre);
        model.addAttribute("refacciones", filtradas);
        return "resultado";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam("nombre") String nombre,
                          @RequestParam("direccion") String direccion,
                          Model model) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        model.addAttribute("nombre", nombre);
        model.addAttribute("direccion", direccion);
        return "mostrarRefaccionaria";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }
}