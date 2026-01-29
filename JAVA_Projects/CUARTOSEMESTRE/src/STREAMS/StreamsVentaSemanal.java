package STREAMS;

import java.util.stream.DoubleStream;
// PROGRAMA CORRECTO
public class StreamsVentaSemanal {
    public static void main(String[] args) {
        // Arreglo de ventas de la semana
        double[] ventas = {25.0, 2570.5, 3984.7, 6318.2, 1349.6, 5678.9, 7659.1};

        // Imprimir esos datos creando un stream
        System.out.print("Las ventas de la semana son: ");
        DoubleStream.of(ventas)
                .forEach(venta -> System.out.printf(" $%.1f", venta));
        imprimirRenglon();

        // Mencionar cuántas ventas superaron los 1000 pesos
        System.out.printf("Número de ventas que superaron los 1000 pesos: %d",
                DoubleStream.of(ventas)
                .filter(venta -> venta > 1000)
                .count()
                );
        imprimirRenglon();

        // Mencionar el total de todas las ventas
        System.out.printf("Total de ventas: %d",
                DoubleStream.of(ventas)
                        .count()
        );
        imprimirRenglon();

        // Mencionar la venta máxima que esté en el rango de $1000 a $2000
        System.out.printf("Venta máxima en el rango de $1000 a $2000: $%.1f",
                DoubleStream.of(ventas)
                        .filter(venta -> venta >= 1000 && venta <= 2000)
                        .max().getAsDouble()
                );
        imprimirRenglon();

        // Mencionar la venta mínima que esté en el rango de $0 a $5000
        System.out.printf("Venta mínima en el rango de $0 a $5000: $%.1f",
                DoubleStream.of(ventas)
                        .filter(venta -> venta >= 0 && venta <= 5000)
                        .min().getAsDouble()
        );
        imprimirRenglon();

        // Mencionar el promedio de ventas de la semana
        System.out.printf("Promedio de ventas de la semana: $%.1f",
                DoubleStream.of(ventas)
                        .filter(venta -> venta >= 0.0)
                        .average().getAsDouble()
        );
        imprimirRenglon();
    }

    public static void imprimirRenglon() {
        System.out.println();
        System.out.println("-------------------------------------------------");
    }
}
