package P06_Arreglos;

import java.util.Scanner;

public class Poblacion2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int tamanioInicial;
        double aumentoPromedio;
        int diasMult;

        System.out.print("Ingresa el tamaño inicial de la población: ");
        tamanioInicial = entrada.nextInt();

        System.out.print("Ingresa el aumento diario promedio : ");
        aumentoPromedio = entrada.nextInt();
        double a1 = tamanioInicial;
        double a2 = (aumentoPromedio * .10) + a1;
        double a3 = (aumentoPromedio * .10) + a2;
        double a4 = (aumentoPromedio * .10) + a3;
        double a5 = (aumentoPromedio * .10) + a4;

        System.out.print("¿Cuántos días se multiplicarán?: ");
        diasMult = entrada.nextInt();

        if (tamanioInicial < 2 && aumentoPromedio < 0 && diasMult < 1) {
            System.err.println("No se admite el(los) valor(es)");
        }
        else if (tamanioInicial >= 2 && aumentoPromedio >= 0 && diasMult >= 1) {
            System.out.println("Día 1: " + a1);
            System.out.println("Día 2: " + a2);
            System.out.println("Día 3: " + a3);
            System.out.println("Día 4: " + a4);
            System.out.println("Día 5: " + a5);
        }
    }
}
