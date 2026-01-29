package EXAMENDIAGNOSTICO.EJERCICIO2;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] palabras = new String[5];
        for(int i=0; i<5; i++){
            System.out.print("Escribe la palabra:");
            palabras[i] = entrada.next();
        }
        System.out.println("\nLos elementos del arreglo en orden inverso son:");
        for(int i=4;i>=0;i--){
            System.out.println(palabras[i]);
        }
    }
}
