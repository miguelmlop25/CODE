package METODOSNUMERICOS;

import java.util.Scanner;

public class Ecuacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("PROGRAMA PARA DETERMINAR LAS RAICES DE UNA ECUACION CUADRATICA");
        System.out.print("Ingresa el valor de a: ");
        float a = entrada.nextFloat();
        System.out.print("Ingresa el valor de b: ");
        float b = entrada.nextFloat();
        System.out.print("Ingresa el valor de c: ");
        float c = entrada.nextFloat();

        float discriminante = (b * b) - 4 * a * c;

        if (discriminante < 0){
            System.out.println("La ecuacion cuadratica no tiene soluciones reales");
        }
        else{
            float raiz = (float) Math.sqrt(discriminante);
            float x1 = (-b + raiz) / (2 * a);
            if(discriminante != 0){
                float x2 = (-b - raiz) / (2 * a);
                System.out.println("Las soluciones son x1: " + x1 + ", y x2: " + x2);
            }
            else {
                System.out.println("La unica solución es: " + x1);
            }
        }

    }
}
