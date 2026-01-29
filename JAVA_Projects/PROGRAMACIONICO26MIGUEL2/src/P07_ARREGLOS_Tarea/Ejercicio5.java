package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio5 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
            int a[], b[], c[];

            a = new int[10];//Arreglo a con 10 elementos
            b = new int[10];//Arreglo b con 10 elementos
            c = new int[20];//Arreglo c contendra 20 elementos a y b

            //Pedimos el arreglo a
            System.out.println("Digite el primer arreglo: ");
            for (int i = 0; i < 10; i++) {
                System.out.print((i + 1) + ". Digite un numero:");
                a[i] = entrada.nextInt();
            }
            //Pedir el arreglo b
            System.out.println("\nDigite el segundo arreglo: ");
            for (int i = 0; i < 10; i++) {
                System.out.print((i + 1) + ". Digite un numero:");
                b[i] = entrada.nextInt();
            }
            //Ahora mezclar los dos arreglos en c
            //vamos a usar el iterados i para a y b
            //el iterador j para el arreglo c
            int j = 0;
            for (int i = 0; i < 10; i++) {
                c[j] = a[i];
                j++;
                c[j] = b[i];
                j++;
            }
            System.out.print("\nEl tercer arreglo es: ");
            for (int i = 0; i < 20; i++) {
                System.out.print(c[i] + " ");
            }
            System.out.println();
        }
}

