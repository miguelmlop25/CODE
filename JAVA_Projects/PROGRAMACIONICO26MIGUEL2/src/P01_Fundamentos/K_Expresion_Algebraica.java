package P01_Fundamentos;
/*
 * Programa para evaluar la expresión ((1.333) * pi * r ^ 3)
 * */
import java.util.Scanner;

public class K_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double pi = 3.1416, r, resultado;
        System.out.println("Dame el valor de r: ");
        r= entrada.nextDouble();


        // Se calcula el resultado
        resultado = (1.333 * pi * (Math.pow(r, 3)));
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}