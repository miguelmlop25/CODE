package P01_Fundamentos;
/*
 * Programa para evaluar la expresión 4x ^ 2 - 2x + 7
 * */
import java.util.Scanner;

public class E_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double x, resultado;
        System.out.println("Dame el valor de x: ");
        x= entrada.nextDouble();

        // Se calcula el resultado
        resultado = (4 * Math.pow(x, 2) - (2 * x) + 7 );
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}