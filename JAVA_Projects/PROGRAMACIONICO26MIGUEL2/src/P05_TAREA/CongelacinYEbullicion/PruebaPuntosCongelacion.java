package P05_TAREA.CongelacinYEbullicion;

import java.util.Scanner;

public class PruebaPuntosCongelacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double temperatura;

        System.out.println("PROGRAMA PARA CALCULAR EL PUNTO DE EBULLICION Y DE CONGELACION DE 3 SUSTANCIAS");
        System.out.println("1.- Conocer que sustancia se congela o hierve a esa temperatura");
        System.out.println("2.- Finalizar programa");
        System.out.println("-----------------------------------------------");
        System.out.println("Seleccione una opción.");

        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la temperatura");
                    temperatura = entrada.nextDouble();
                    PuntosCongelacion A1 = new PuntosCongelacion(temperatura);
                    System.out.println("El ALCOHOL ETILICO esta en su punto de congelacion: " + A1.estaEtilCongelado());
                    System.out.println("El ALCOHOL ETILICO esta en su punto de ebullicion: " + A1.estaEtilHirviendo());
                    System.out.println("-----------------------------------------------------------------");
                    System.out.println("El OXIGENO esta en su punto de congelacion: " + A1.estaOxigenoCongelado());
                    System.out.println("El OXIGENO esta en su punto de ebullicion: " + A1.estaOxigenoHirviendo());
                    System.out.println("-----------------------------------------------------------------");
                    System.out.println("El AGUA esta en su punto de congelacion: " + A1.estaAguaCongelada());
                    System.out.println("El AGUA esta en su punto de ebullicion: " + A1.estaAguaHirviendo());
                    System.out.println("-----------------------------------------------------------------");

                    System.out.println("Seleccione una opción");
                    break;

                case 2:
                    System.out.println("Saliendo... ");
                    break;
                default:
                    System.out.println("Opción no válida, Escoge entre 1 y 2");
                    break;
            }
        } while (opcion != 2);
    }
}


