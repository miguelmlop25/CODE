package com.miguelmonroy.refacciones.service;

import com.miguelmonroy.refacciones.models.Refaccion;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RefaccionServiceImpl implements IRefaccionService {
    private List<Refaccion> listaRefacciones;

    public RefaccionServiceImpl() {
        listaRefacciones = new ArrayList<>();

        listaRefacciones.add(new Refaccion(1, "Filtro de aceite", "Motor", 2023, 120.50f));
        listaRefacciones.add(new Refaccion(2, "Bujía iridium", "Encendido", 2022, 95.00f));
        listaRefacciones.add(new Refaccion(3, "Pastillas de freno", "Frenos", 2024, 310.99f));
        listaRefacciones.add(new Refaccion(4, "Amortiguador trasero", "Suspensión", 2021, 850.00f));
        listaRefacciones.add(new Refaccion(5, "Filtro de aire", "Motor", 2020, 180.75f));
        listaRefacciones.add(new Refaccion(6, "Disco de freno", "Frenos", 2023, 450.00f));
        listaRefacciones.add(new Refaccion(7, "Batería 12V", "Eléctrico", 2022, 1350.00f));
        listaRefacciones.add(new Refaccion(8, "Radiador", "Enfriamiento", 2021, 2200.00f));
        listaRefacciones.add(new Refaccion(9, "Alternador", "Eléctrico", 2020, 3200.00f));
        listaRefacciones.add(new Refaccion(10, "Sensor de oxígeno", "Motor", 2023, 950.00f));
        listaRefacciones.add(new Refaccion(11, "Aceite sintético 5W-30", "Lubricantes", 2024, 280.00f));
        listaRefacciones.add(new Refaccion(12, "Correa de distribución", "Motor", 2023, 1200.00f));
        listaRefacciones.add(new Refaccion(13, "Bobina de encendido", "Encendido", 2022, 450.00f));
        listaRefacciones.add(new Refaccion(14, "Rótula de dirección", "Dirección", 2021, 380.00f));
        listaRefacciones.add(new Refaccion(15, "Termostato", "Enfriamiento", 2023, 220.00f));
        listaRefacciones.add(new Refaccion(16, "Bomba de agua", "Enfriamiento", 2022, 850.00f));
        listaRefacciones.add(new Refaccion(17, "Silenciador completo", "Escape", 2021, 1800.00f));
        listaRefacciones.add(new Refaccion(18, "Catalizador", "Escape", 2024, 4200.00f));
        listaRefacciones.add(new Refaccion(19, "Sensor MAP", "Motor", 2023, 680.00f));
        listaRefacciones.add(new Refaccion(20, "Junta de culata", "Motor", 2022, 950.00f));
        listaRefacciones.add(new Refaccion(21, "Bomba de freno", "Frenos", 2021, 2100.00f));
        listaRefacciones.add(new Refaccion(22, "Cilindro maestro", "Frenos", 2023, 1250.00f));
        listaRefacciones.add(new Refaccion(23, "Lámpara H4", "Eléctrico", 2022, 150.00f));
        listaRefacciones.add(new Refaccion(24, "Motor de arranque", "Eléctrico", 2021, 2800.00f));
        listaRefacciones.add(new Refaccion(25, "Buje de barra estabilizadora", "Suspensión", 2023, 180.00f));
        listaRefacciones.add(new Refaccion(26, "Muelle helicoidal", "Suspensión", 2022, 650.00f));
        listaRefacciones.add(new Refaccion(27, "Cremallera de dirección", "Dirección", 2021, 3200.00f));
        listaRefacciones.add(new Refaccion(28, "Bomba de dirección hidráulica", "Dirección", 2023, 1850.00f));
        listaRefacciones.add(new Refaccion(29, "Filtro de combustible", "Combustible", 2022, 320.00f));
        listaRefacciones.add(new Refaccion(30, "Bomba de gasolina", "Combustible", 2021, 1450.00f));
        listaRefacciones.add(new Refaccion(31, "Inyector de combustible", "Combustible", 2024, 980.00f));
        listaRefacciones.add(new Refaccion(32, "Sensor de velocidad", "Transmisión", 2023, 420.00f));
        listaRefacciones.add(new Refaccion(33, "Aceite de transmisión", "Lubricantes", 2022, 350.00f));
        listaRefacciones.add(new Refaccion(34, "Embrague completo", "Transmisión", 2021, 3800.00f));
        listaRefacciones.add(new Refaccion(35, "Kit de distribución", "Motor", 2023, 2500.00f));
        listaRefacciones.add(new Refaccion(36, "Sensor de temperatura", "Enfriamiento", 2022, 190.00f));
        listaRefacciones.add(new Refaccion(37, "Ventilador radiador", "Enfriamiento", 2021, 1200.00f));
        listaRefacciones.add(new Refaccion(38, "Faro delantero derecho", "Carrocería", 2024, 2800.00f));
        listaRefacciones.add(new Refaccion(39, "Retrovisor izquierdo", "Carrocería", 2023, 750.00f));
        listaRefacciones.add(new Refaccion(40, "Parabrisas", "Carrocería", 2022, 4200.00f));
        listaRefacciones.add(new Refaccion(41, "Sensor de estacionamiento", "Seguridad", 2021, 850.00f));
        listaRefacciones.add(new Refaccion(42, "Cámara de reversa", "Seguridad", 2023, 1500.00f));
        listaRefacciones.add(new Refaccion(43, "Fusible 30A", "Eléctrico", 2022, 25.00f));
        listaRefacciones.add(new Refaccion(44, "Relé de arranque", "Eléctrico", 2021, 120.00f));
        listaRefacciones.add(new Refaccion(45, "Aceite de dirección", "Lubricantes", 2024, 280.00f));
        listaRefacciones.add(new Refaccion(46, "Kit de junta motor", "Motor", 2023, 1800.00f));
        listaRefacciones.add(new Refaccion(47, "Rótula de suspensión", "Suspensión", 2022, 420.00f));
        listaRefacciones.add(new Refaccion(48, "Terminal de dirección", "Dirección", 2021, 280.00f));
        listaRefacciones.add(new Refaccion(49, "Filtro de polen", "Climatización", 2023, 320.00f));
        listaRefacciones.add(new Refaccion(50, "Compresor de A/C", "Climatización", 2022, 4800.00f));
    }

    @Override
    public List<Refaccion> buscarTodas() {
        return new ArrayList<>(listaRefacciones);
    }

    @Override
    public Refaccion buscarPorId(int idRefaccion) {
        for (Refaccion refaccion : listaRefacciones) {
            if (refaccion.getId() == idRefaccion) {
                return refaccion;
            }
        }
        return null;
    }

    @Override
    public List<Refaccion> findByCategoria(String categoria) {
        return listaRefacciones.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    @Override
    public List<Refaccion> findByAnio(int anio) {
        return listaRefacciones.stream()
                .filter(r -> r.getAnio_fabricacion() == anio)
                .collect(Collectors.toList());
    }

    @Override
    public double getAveragePriceByCategoria(String categoria) {
        return listaRefacciones.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .mapToDouble(Refaccion::getPrecio_unitario)
                .average()
                .orElse(0);
    }

    @Override
    public List<Refaccion> findByCategoriaAndAnioBetween(String categoria, int inicio, int fin) {
        return listaRefacciones.stream()
                .filter(r -> r.getCategoria().equalsIgnoreCase(categoria))
                .filter(r -> r.getAnio_fabricacion() >= inicio && r.getAnio_fabricacion() <= fin)
                .collect(Collectors.toList());
    }

    @Override
    public List<Refaccion> findByPrecioGreaterThan(float precio) {
        return listaRefacciones.stream()
                .filter(r -> r.getPrecio_unitario() > precio)
                .collect(Collectors.toList());
    }

    @Override
    public List<Refaccion> findByNombreContainingIgnoreCase(String palabra) {
        return listaRefacciones.stream()
                .filter(r -> r.getNombre_refaccion().toLowerCase().contains(palabra.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Refaccion> findAllSortedByAnioAsc() {
        List<Refaccion> sorted = new ArrayList<>(listaRefacciones);
        sorted.sort(Comparator.comparingInt(Refaccion::getAnio_fabricacion));
        return sorted;
    }

    @Override
    public List<Refaccion> findByNombreExacto(String nombre) {
        return listaRefacciones.stream()
                .filter(r -> r.getNombre_refaccion().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }
}