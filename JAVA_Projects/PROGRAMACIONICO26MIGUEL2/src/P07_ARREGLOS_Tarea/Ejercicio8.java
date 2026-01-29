package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int arreglo[] = new int[10]; //Creamos el Arreglo 10 elementos enteros
        int numero,posicion;

        System.out.println("llenamos el arreglo");
        for (int i=0;i<8;i++){
            System.out.print((i)+". Digite un numero: ");
            arreglo[i] = entrada.nextInt();
        }
        System.out.println("\nDigite un numero: ");
        numero = entrada.nextInt();
        System.out.println("Digite una posicion: ");
        posicion = entrada.nextInt();

        //Correr una posicion los elementos detras de la posicion que el usuario quiere
        for(int i=7;i>=posicion;i--){ // 1-2-3-numero-4-5-6
            arreglo[i+1] = arreglo[i];
        }
        arreglo[posicion] = numero;//Instertar numero en la posicion requerida
        System.out.println("El nuevo arreglo es: ");
        for (int i=0;i<9;i++){
            System.out.println("Posicion" +i+": "+arreglo[i]);
        }
    }
}
