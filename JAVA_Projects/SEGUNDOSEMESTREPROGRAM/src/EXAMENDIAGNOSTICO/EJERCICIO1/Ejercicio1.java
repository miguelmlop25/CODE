package EXAMENDIAGNOSTICO.EJERCICIO1;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] valores = new String[10];
        for(int i=0; i<10; i++){
            System.out.print("Escribe los valores: ");
            valores[i] = entrada.next();
        }
        System.out.println("\nLos elementos del arreglo son:");
        for(int i=0;i<10;i++){
            int cuadrado = (int) Math.pow(Double.parseDouble(valores[i]), 2);
            int cubo = (int) Math.pow(Double.parseDouble(valores[i]), 3);
            System.out.println(valores[i] + "\s\s\s\s\s\s" + cuadrado + "\s\s\s\s\s\s" + cubo);
        }
    }
}




