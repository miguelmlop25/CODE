package P01_Fundamentos;
/*
* Programa para evaluar la expresión raíz(b ^ 3) - (4 * a * c)
* */
import java.util.Scanner;

public class A_expresion_a {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double a, b, c, resultado;
        // Se leen los 3 valores de entrada
        System.out.println("Dame el valor de a: ");
        a= entrada.nextDouble();
        System.out.println("Dame el valor de b: ");
        b= entrada.nextDouble();
        System.out.println("dame el valor de c: ");
        c= entrada.nextDouble();

        // Sec calcula el resultado
        resultado =Math.sqrt(Math.pow(b, 3))- (4 * a * c);
        // Imprimir el resultado
        System.out.println("El resultado es " + resultado);
    }
}
