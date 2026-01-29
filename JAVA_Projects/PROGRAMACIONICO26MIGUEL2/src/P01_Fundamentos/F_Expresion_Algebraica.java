package P01_Fundamentos;
/*
 * Programa para evaluar la expresión ((x + y) / x) - (3x / 5)
 * */
import java.util.Scanner;

public class F_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double x, y, resultado;
        System.out.println("Dame el valor de x: ");
        x= entrada.nextDouble();
        System.out.println("Dame el valor de y: ");
        y= entrada.nextDouble();

        // Se calcula el resultado
        resultado = ((x + y) / x) - (3 * x / 5);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}