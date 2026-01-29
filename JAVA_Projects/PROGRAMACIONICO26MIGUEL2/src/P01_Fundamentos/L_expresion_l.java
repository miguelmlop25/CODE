package P01_Fundamentos;
/*
 * Programa para evaluar la expresión (x2-x1) ^ 2 + (y2-y1) ^ 2
 * */
import java.util.Scanner;
public class L_expresion_l {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double resultado, x2, x1, y2, y1;
        System.out.println("Dame el valor de x1: ");
        x1= entrada.nextDouble();
        System.out.println("Dame el valor de x2: ");
        x2= entrada.nextDouble();
        System.out.println("Dame el valor de y1: ");
        y1= entrada.nextDouble();
        System.out.println("Dame el valor de y2: ");
        y2= entrada.nextDouble();

        // Se calcula el resultado
        resultado =(Math.pow(x2 - x1, 2) + Math.pow(y2 -y1, 2));
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}
