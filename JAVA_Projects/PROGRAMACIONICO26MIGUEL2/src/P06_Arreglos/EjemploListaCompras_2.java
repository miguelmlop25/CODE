package P06_Arreglos;

import java.util.Scanner;

public class EjemploListaCompras_2 {
    public static void main(String[] args) {
        final int NUM_ELEMENTOS=5;
        String[] listaCompras = new String[NUM_ELEMENTOS];
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingresa los articulos para conformar " +
                "la lista de compras:");

        // Lee datos del primer articulo
        System.out.print("Primer articulo: ");
        listaCompras[0]= entrada.nextLine();

        // Lee datos del segundo articulo
        System.out.print("Segundo articulo: ");
        listaCompras[1]= entrada.nextLine();

        // Lee datos del tercer articulo
        System.out.print("Tercer articulo: ");
        listaCompras[3]= entrada.nextLine();

        // Lee datos del cuarto articulo
        System.out.print("Cuarto articulo: ");
        listaCompras[3]= entrada.nextLine();

        // Lee datos del último articulo
        System.out.print("Último articulo: ");
        listaCompras[4]= entrada.nextLine();

        // Muestra los valores almacenados
        System.out.println("Los articulos a comprar son: ");
        System.out.println(listaCompras[0]);
        System.out.println(listaCompras[1]);
        System.out.println(listaCompras[2]);
        System.out.println(listaCompras[3]);
        System.out.println(listaCompras[4]);
    }
}
