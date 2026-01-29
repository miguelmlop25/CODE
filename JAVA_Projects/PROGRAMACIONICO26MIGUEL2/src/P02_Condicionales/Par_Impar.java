package P02_Condicionales;

import java.util.Scanner;
/*
 *  Identificar si dos números son pares, impares o	uno	es par y el otro impar
 * */
public class Par_Impar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero1, numero2;
        System.out.println("Digite el primer número: ");
        numero1 = entrada.nextInt();
        System.out.println("Digite el segundo número: ");
        numero2 = entrada.nextInt();

        if(numero1 % 2 == 0){
            System.out.println("Un número " + numero1 + " es par");
        }
        else{
            System.out.println("Un número " + numero1 + " es impar");
        }


        if(numero2 % 2 == 0){
            System.out.println("El otro número " + numero2 + " es par");
        }
        else{
            System.out.println("El otro número " + numero2 + " es impar");
        }
    }
}