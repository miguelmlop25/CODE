package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (a + b) / (c - d)
 * */
import java.util.Scanner;

public class D_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double a, b, c, d, resultado;
        System.out.println("Dame el valor de a: ");
        a= entrada.nextDouble();
        System.out.println("Dame el valor de b: ");
        b= entrada.nextDouble();
        System.out.println("Dame el valor de c: ");
        c= entrada.nextDouble();
        System.out.println("Dame el valor de d: ");
        d= entrada.nextDouble();

        // Se calcula el resultado
        resultado = (a + b) / (c - d);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);

    }
}