package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (2 * pi * r)
 * */
import java.util.Scanner;

public class J_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double pi = 3.1416, r, resultado;
        System.out.println("Dame el valor de r: ");
        r= entrada.nextDouble();


        // Se calcula el resultado
        resultado = (2 * pi * r);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}