package P05_TAREA.ClaseGramosGrasa;

import java.util.Scanner;

public class PruebaGramosGrasa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double cantidadGramos;
        double cantidadCaloriasTotal;
        double caloriasDeGrasa;
        double porcentaje;

        System.out.println("PROGRAMA PARA CALCULAR EL PORCENTAJE DE CALORIAS DE UN ALIMENTO");
        System.out.println("1.- Calcular las calorías de la grasa");
        System.out.println("2.- Calcule el porcentaje de calorias de grasa");
        System.out.println("3.- Finalizar programa");
        System.out.println("-----------------------------------------------");
        System.out.println("Seleccione una opción.");

        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la cantidad de gramos del alimento");
                    cantidadGramos = entrada.nextDouble();
                    GramosGrasa V1 = new GramosGrasa(cantidadGramos);
                    System.out.println("La cantidad de calorias de Grasa es: " + V1.obtenerCaloriasDeGrasa());
                    System.out.println("Seleccione una opción");
                    break;
                case 2:
                    System.out.println("Ingrese la CANTIDAD TOTAL DE CALORIAS del alimento y CALORIAS DE GRASA");
                    cantidadCaloriasTotal = entrada.nextDouble();
                    caloriasDeGrasa = entrada.nextDouble();
                    if (caloriasDeGrasa > cantidadCaloriasTotal) {
                        System.out.println("EROR LOS NUMEROS SON INVALIDOS");
                    }

                    System.out.println("El porcentaje de Calorias que provienen de la Grasa es: " + (porcentaje =  caloriasDeGrasa / cantidadCaloriasTotal * 100.0) + "% ");
                    if (porcentaje < 30) {
                        System.out.println("La comida es baja en grasa");
                    }
                    System.out.println("Seleccione una opción");
                    break;
                case 3:
                    System.out.println("Saliendo... ");
                    break;
                default:
                    System.out.println("Opción no válida, Escoge entre 1 y 2");
                    break;
            }
        } while (opcion != 3);
    }
}

