package P07_ARREGLOS_Tarea;

import java.util.Scanner;

public class Ejercicio6 {
    public static  void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int a[], b[], c[];
        int i, j;

        a = new int[12];//Arreglo a[] con 12 elementos
        b = new int[12];
        c = new int[24];//Arreglo c[] contendra a a[] y b[]

        //Pedimos el arreglo a
        System.out.println("Digite el primer arreglo: ");
        for (i = 0; i < 12; i++) {
            System.out.print((i + 1) + ". Digite un numero:");
            a[i] = entrada.nextInt();
        }
        //Pedir el arreglo b
        System.out.println("Digite el segundo arreglo: ");
        for (i = 0; i < 12; i++) {
            System.out.print((i + 1) + ". Digite un numero:");
            b[i] = entrada.nextInt();
        }
        //Ahora mezclar los dos arreglos a[] y b[]
        //el iterador i sera los arreglos a[] y b[]
        //y el iterador j para el arreglo c[]

        i = 0;
        j = 0;
        while (i < 12) {
            //Copiar los 3 elementos de a
            for (int k = 0; k < 3; k++) {
                c[j] = a[i + k];
                j++;
            }
            //Ahora copiamos 3 elementos de b
            for (int k = 0; k < 3; k++) {
                c[j] = b[i + k];
                j++;
            }
            i += 3;
        }
        System.out.print("El tercer arreglo es: ");
        for (i = 0; i < 24; i++) {
            System.out.print(c[i] + " - ");

        }
        System.out.println();
    }
}
