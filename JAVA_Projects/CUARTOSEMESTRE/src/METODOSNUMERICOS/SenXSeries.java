package METODOSNUMERICOS;

import java.util.Scanner;

public class SenXSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de x: ");
        double x = sc.nextDouble();

        double resultado = 0.0;
        int signo = 1;
        double termino = x;

        for (int i = 1; i <= 5; i++) {
            if (i % 2 != 0) {
                termino = Math.pow(x, i) / factorial(i);
            } else {
                termino = -Math.pow(x, i) / factorial(i);
            }

            resultado += termino * signo;
            signo = -signo;

            System.out.println("Resultado después de agregar el término " + i + ": " + resultado);
        }
    }

    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n-1);
    }
}
