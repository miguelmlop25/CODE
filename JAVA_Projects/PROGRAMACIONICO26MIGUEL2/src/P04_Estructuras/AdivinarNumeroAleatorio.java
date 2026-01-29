package P04_Estructuras;

import java.util.Scanner;

public class AdivinarNumeroAleatorio {
    public static void main(String[] args ) {
        Scanner entrada = new Scanner(System.in);
        int numero, aleatorio, contador=0;
        aleatorio=(int)(Math.random() * 100 + 1);
        do {
            System.out.println("Introduce un numero entre 1 y 100: ");
            numero = entrada.nextInt();
            // Si el aleatorio es mayor que el número, mostrar "Escribe un número mayor"
            // Si el aleatorio es menor, mostrar "Escribe un número menor"
            if (aleatorio > numero){
                System.out.println("Escribe un número mayor");
            } else if (aleatorio < numero){
                System.out.println("Escribe un número menor");
            }
            contador++;
        } while (aleatorio != numero);
        System.out.println("Adivinaste en "+ contador + " intentos.");
    }
}
