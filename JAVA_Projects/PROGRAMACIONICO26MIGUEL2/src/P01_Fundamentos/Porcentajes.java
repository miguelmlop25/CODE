package P01_Fundamentos;
// Creado por Miguel Monroy Lopez el 18 de agosto de 2021
/*
 Este programa pide un número y calcula su 5%, 10% y 15%
*/
        import java.util.Scanner;
public class Porcentajes {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        int numero;
        double porcentaje1, porcentaje2, porcentaje3;
        System.out.println();
        System.out.println("Programa para calcular el 5%, 10% y 15% de un número");
        System.out.print("Dame un número: ");
        numero = entrada.nextInt();
        porcentaje1 = numero * 5 / 100;
        porcentaje2 = numero * 10 / 100;
        porcentaje3 = numero * 15 / 100;
        System.out.println("Número original: " + numero);
        System.out.println("Su 5% es: " + porcentaje1);
        System.out.println("Su 10% es: " + porcentaje2);
        System.out.println("Su 15% es: " + porcentaje3);
    }
}