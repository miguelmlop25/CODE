package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (3x + 2y) / (2z)
 * */
import java.util.Scanner;

public class C_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double x, y, z, resultado;
        System.out.println("Dame el valor de x: ");
        x= entrada.nextDouble();
        System.out.println("Dame el valor de y: ");
        y= entrada.nextDouble();
        System.out.println("Dame el valor de z: ");
        z= entrada.nextDouble();

        // Se calcula el resultado
        resultado = (3 * x + 2 * y) /  (2 * z);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);

    }
}