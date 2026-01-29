package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (y2-y1) / (x2-x1)
 * */
import java.util.Scanner;
public class i_Expresion_Algebraica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double y2, y1, x2, x1, resultado;
        System.out.println("Dame el valor de y2: ");
        y2= entrada.nextDouble();
        System.out.println("Dame el valor de y1: ");
        y1= entrada.nextDouble();
        System.out.println("Dame el valor de x2: ");
        x2= entrada.nextDouble();
        System.out.println("Dame el valor de x1: ");
        x1= entrada.nextDouble();

        // Se calcula el resultado
        resultado = (y2-y1) / (x2-x1);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}