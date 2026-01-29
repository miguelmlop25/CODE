package STREAMS;

import java.util.stream.DoubleStream;
// HECHO CON CHATGPT
public class VentasSemana {
    public static void main(String[] args) {
        // Arreglo de ventas de la semana
        double[] ventas = { 25.0, 2312.0, 4567.0, 7890.0, 1234.0, 5678.0, 9999.0 };

        // Imprimir esos datos creando un stream
        System.out.println("Ventas de la semana: ");
        DoubleStream.of(ventas).forEach(System.out::println);

        // Mencionar cuántas ventas superaron los 1000 pesos
        long ventasSuperadas = DoubleStream.of(ventas)
                .filter(ventaS -> ventaS >= 1000)
                .count();
        System.out.println("Número de ventas mayores a 1000: " + ventasSuperadas);

        // Mencionar el total de todas las ventas
        long ventasTotal = DoubleStream.of(ventas)
                .filter(ventaS -> ventaS >= 0)
                .count();
        System.out.println("Número total de ventas: " + ventasTotal);

        // Mencionar la venta máxima que esté en el rango de $1000 a $2000
        double maxima = DoubleStream.of(ventas)
                .filter(ventaS -> ventaS >= 1000 && ventaS <= 2000)
                .max()
                .orElse(Double.NaN);
        System.out.println("La venta máxima que esté en el rango de $1000 a $2000: " + maxima);

        // Mencionar la venta mínima que esté en el rango de $0 a $5000
        double minimo = DoubleStream.of(ventas)
                .filter(ventaS -> ventaS >= 0 && ventaS <= 5000)
                .min()
                .orElse(Double.NaN);
        System.out.println("La venta mínima que esté en el rango de $0 a $5000: " + minimo);

        // Mencionar el promedio de ventas de la semana
        double promedio = DoubleStream.of(ventas)
                .filter(ventaS -> ventaS >= 0)
                .average()
                .orElse(Double.NaN);
        System.out.println("Promedio de las ventas a la semana: " + promedio);
    }
}
