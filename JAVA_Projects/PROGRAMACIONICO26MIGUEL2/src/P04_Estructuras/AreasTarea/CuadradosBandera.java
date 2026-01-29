package P04_Estructuras.AreasTarea;

import java.util.Scanner;

public class CuadradosBandera {
    public static void main(String[] args){
        Scanner entrada=new Scanner(System.in);
        int numero;
        System.out.print("Escribe un número (negativo para terminar): ");
        numero = entrada.nextInt();
        while (numero >= 0){
            System.out.printf("%d\t%f%n", numero, Math.pow(numero, 2));
            System.out.print("Escribe un número (negativo para terminar): ");
            numero= entrada.nextInt();
        }
    }
}
