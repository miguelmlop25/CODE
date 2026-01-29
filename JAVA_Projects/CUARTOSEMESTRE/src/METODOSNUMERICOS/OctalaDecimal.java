package METODOSNUMERICOS;

import java.util.Scanner;

public class OctalaDecimal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese un número octal: ");
        String octal = input.next();

        int decimal = 0;
        int potencia = 0;

        for (int i = octal.length() - 1; i >= 0; i--) {
            int digito = octal.charAt(i) - '0';
            decimal += digito * Math.pow(8, potencia);
            potencia++;
        }

        System.out.println("El número decimal es: " + decimal);
    }
}
