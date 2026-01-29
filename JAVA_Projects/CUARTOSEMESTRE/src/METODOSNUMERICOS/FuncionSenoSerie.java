package METODOSNUMERICOS;

import java.lang.Math;

public class FuncionSenoSerie {
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n-1);
        }
    }

    public static void sinSeries(double x, int n) {
        double sinApprox = 0;
        double trueSin = Math.sin(x);
        System.out.println("n\tAproximación\t\tError");
        for (int i = 0; i < n; i++) {
            double term = Math.pow(-1, i) * Math.pow(x, 2*i+1) / factorial(2*i+1);
            sinApprox += term;
            double error = Math.abs(sinApprox - trueSin);
            System.out.printf("%d\t%.10f\t%.15f\n", i+1, sinApprox, error);
            if (i == 14) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        double x = 1.5;
        int n = 15;
        sinSeries(x, n);
    }
}
