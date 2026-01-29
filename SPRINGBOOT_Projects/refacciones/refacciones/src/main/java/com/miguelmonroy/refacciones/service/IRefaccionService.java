package com.miguelmonroy.refacciones.service;

import com.miguelmonroy.refacciones.models.Refaccion;

import java.util.List;

public interface IRefaccionService {
    List<Refaccion> buscarTodas();
    Refaccion buscarPorId(int idRefaccion);
    List<Refaccion> findByCategoria(String categoria);
    List<Refaccion> findByAnio(int anio);
    double getAveragePriceByCategoria(String categoria);
    List<Refaccion> findByCategoriaAndAnioBetween(String categoria, int inicio, int fin);
    List<Refaccion> findByPrecioGreaterThan(float precio);
    List<Refaccion> findByNombreContainingIgnoreCase(String palabra);
    List<Refaccion> findAllSortedByAnioAsc();
    List<Refaccion> findByNombreExacto(String nombre);
}