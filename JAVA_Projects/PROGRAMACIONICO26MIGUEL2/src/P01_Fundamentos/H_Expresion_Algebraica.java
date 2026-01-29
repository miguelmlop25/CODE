package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (xyz)
 * */
import java.util.Scanner;

public class H_Expresion_Algebraica {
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
        resultado = (x * y * z);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}