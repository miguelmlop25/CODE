package P02_Condicionales;

import java.util.Scanner;

/*
* Creado por Miguel Monroy López
* Este programa lee un numero y evalua si es par o impar
* */
public class ParImpar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        System.out.println("Definir si un número es par o impar");
        System.out.println("Dame un número: ");
        numero = entrada.nextInt();
        if(numero % 2 == 0) {
            System.out.println("El número " + numero + " es par");
        }
        else{
            System.out.println("El número " + numero + " es impar");
        }

    }

}
