package METODOSNUMERICOS;

import java.util.Scanner;

public class BinarioaDecimal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese un número binario: ");
        String binario = input.next();

        int decimal = 0;
        int potencia = 0;

        for (int i = binario.length() - 1; i >= 0; i--) {
            if (binario.charAt(i) == '1') {
                decimal += Math.pow(2, potencia);
            }
            potencia++;
        }

        System.out.println("El número decimal es: " + decimal);
    }
}
