package P04_Estructuras;

import java.util.Scanner;

public class GraficosConEstructuras {
    public static void main(String[] args) {
        int asteriscos=0;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Peograma que muestra asteriscos");
        while (asteriscos != -1) {
            System.out.print("Digita un número entre 1 y 30 (-1 para finalizar el programa): ");
            asteriscos = entrada.nextInt();
            if (asteriscos > 30) {
                continue;
            }

            for (int n = 1; n <= asteriscos; n++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
