package CONDICIONALES;

public class Condiciones {
    public static void main(String[] args) {
        int a = 5, b = 5, c = 7, d = 7, e = 10, f = 10;
        int x = 0;
        int y = 1;

        // PRIMERA CONDICION
        if ((a == b && c == d) || c == f) {
            System.out.println("1ra condición cumplida");
            x = y;
        }

        // SEGUNDA CONDICION
        if (a == b || c == d || e == f) {
            System.out.println("2da condición cumplida");
            x = 1;
        }

        // TERCERA CONDICION
        if (a == b && c == d && e == f) {
            System.out.println("3ra condición cumplida");
            x = 1;
        }

        // Imprimir el resultado
        System.out.println("El valor de x es: " + x);
    }
}
