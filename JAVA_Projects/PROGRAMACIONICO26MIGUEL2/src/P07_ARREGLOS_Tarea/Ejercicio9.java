package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int arreglo[] = new int[10];//Creamos el arreglo de 10 elementos enteros
        int ultimo;

        System.out.println("Llenar el arreglo");
        for (int i=0;i<10;i++) {
            System.out.print(i+ ". Digite un numero: ");
            arreglo[i] = entrada.nextInt();
        }
        ultimo = arreglo[9]; //Guardamos el ultimo elemento
        for(int i=8;i>=0;i--){ // Avanzar una posición abajo en el arreglo
            arreglo[i+1] = arreglo[i];
        }
        arreglo[0] = ultimo; // Ponemos el ultimo elemento como el primero
        System.out.println("\nEl ultimo arreglo");
        for (int i=0;i<10;i++){
            System.out.println(i+"Numero: "+arreglo[i]);
        }
    }
}

