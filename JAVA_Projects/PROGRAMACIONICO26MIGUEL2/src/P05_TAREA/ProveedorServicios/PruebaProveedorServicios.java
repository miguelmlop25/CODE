package P05_TAREA.ProveedorServicios;

import java.util.Scanner;

public class PruebaProveedorServicios {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double min;

        System.out.println("PROVEEDOR DE SERVICIOS MÓVILES");
        System.out.println("Factura Mensual");
        System.out.println("Para conocer su cobro total seleccione un paquete");
        System.out.println("1.- Paquete A (Por $ 39.99 al mes, se proporcionan 450 minutos)");
        System.out.println("2.- Paquete B (Por $ 59.99 al mes se proporcionan 900 minutos)");
        System.out.println("3.- Paquete C (Por $ 69.99 por mes se proporcionan minutos ilimitados)");
        System.out.println("4.- Cerrar programa");
        System.out.println("-----------------------------------------------");
        System.out.println("Seleccione una opción.");

        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la cantidad de minutos adicionales utilizados");
                    min = entrada.nextDouble();
                    ProveedorServicios P1 = new ProveedorServicios(min);
                    System.out.println("Cargo Total: $" + P1.obtenerPaqueteA());
                    System.out.println("Seleccione una opción");
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad de minutos adicionales utilizados");
                    min = entrada.nextDouble();
                    ProveedorServicios P2 = new ProveedorServicios(min);
                    System.out.println("Cargo Total: $" + P2.obtenerPaqueteB());
                    System.out.println("Seleccione una opción");
                    break;
                case 3:
                    System.out.println("Su paquete incluye minutos ilimitados");
                    System.out.println("Cargo Total: $69.99" );
                    System.out.println("Seleccione una opción");
                    break;
                case 4:
                    System.out.println("Saliendo... ");
                    break;
                default:
                    System.out.println("Opción no válida, Escoge entre 1 y 3 ");
                    break;
            }
        } while (opcion != 4);
    }
}
