package STREAMS;

import java.util.stream.DoubleStream;

public class CalificacionesDoubleStream {
    public static void main(String[] args) {
        // Dado el siguiente arreglo de calificaciones
        double[] calificaciones = {3.2, 10.0, 6.7, 5.1, 4.6, 7.8, 8.2, 7.5, 5.8, 8.7};

        // Imprimir las calificaciones originales
        System.out.println("Calificaciones originales: ");
        DoubleStream.of(calificaciones).forEach(System.out::println);

        // Promedio de aquellos que pasaron
        double promedio = DoubleStream.of(calificaciones)
                .filter(calif -> calif >= 6.0) // se filtran aquellos que pasaron
                .average() // obtener el promedio
                .orElse(Double.NaN);
        System.out.println("Promedio de aquellos que pasaron: " + promedio);

        // Número de alumnos reprobados
        long reprobados = DoubleStream.of(calificaciones)
                .filter(calif -> calif < 6.0) // se filtran los que reprobaron
                .count(); // se cuentan todos los elementos
        System.out.println("Número de alumnos reprobados: " + reprobados);

        // Calificación máxima de los que están entre 6.0 y 8.0
        double maxima = DoubleStream.of(calificaciones)
                .filter(calif -> calif >= 6.0 && calif <= 8.0) // se filtran las que están entre 6.0 y 8.0
                .max() // obtener calificación máxima
                .orElse(Double.NaN);
        System.out.println("Calificación máxima de los que están entre 6.0 y 8.0: " + maxima);

        // Calificación mínima de los que están entre 4.0 y 6.0
        double minimo = DoubleStream.of(calificaciones)
                .filter(calif -> calif >= 4.0 && calif < 6.0) // se filtran los que están entre 4.0 y 6.0
                .min() // obtener calificación mínima
                .orElse(Double.NaN);
        System.out.println("Calificación mínima de los que están entre 4.0 y 6.0: " + minimo);

        // Sumar un punto a todos y mostrarlos
        System.out.println("Calificaciones en las cuales se les sumó un punto a todos:");
        DoubleStream.of(calificaciones)
                .map(calif -> calif + 1.0) // Sumar un punto a cada calificación
                .forEach(System.out::println);
    }
}
