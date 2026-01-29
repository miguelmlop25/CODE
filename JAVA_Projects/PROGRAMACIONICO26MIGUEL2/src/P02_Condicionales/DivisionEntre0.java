package P02_Condicionales;

import java.util.Scanner;

/*
* Este programa sirve para determinar si es posible hacer la division entre el numero1 y el numero2
*
**/
public class DivisionEntre0 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero1, numero2, resultado;
        System.out.println("Determinar si es posible hacer la division entre el numero1 y el numero2");
        System.out.println("Dame un número1: ");
        numero1 = entrada.nextInt();
        System.out.println("Dame un número2: ");
        numero2 = entrada.nextInt();

        if(numero2 == 0) {
            System.out.println("No se puede hacer la division ");
        }
        else {
            resultado = numero1 / numero2;
            System.out.println("El resultado de la división es: " + resultado);
        }
    }
}

