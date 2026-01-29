package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (x ^ 2 + y ^ 2) / z ^ 2
 * */
import java.util.Scanner;

public class B_Expresion_Algebraica {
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
        resultado = (Math.pow(x, 2) + Math.pow(y, 2)) / Math.pow(z, 2);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);

    }

}
