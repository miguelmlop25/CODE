package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio4 {
    public static  void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numeros[] = new int[10];  //Arreglo de 10 elementos
        //Pedimos el arreglo
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) +". Digite un numero:");
            numeros[i] = entrada.nextInt();
        }
        System.out.print("El resultado es:");
        for (int i = 0; i < 5; i++){
            System.out.print(numeros[i] +" "); //primer, segundo
            System.out.print(numeros[9-i]+ " "); // el ultimo, penultimo
        }
    }
}
