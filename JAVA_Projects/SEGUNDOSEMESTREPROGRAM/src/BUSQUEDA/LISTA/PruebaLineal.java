package BUSQUEDA.LISTA;

import java.util.Scanner;

public class PruebaLineal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] listaPalabras = Vocabulario.listaDesordenada;
        BusquedaLineal Lineal = new BusquedaLineal(listaPalabras);
        System.out.println("Dame la pañabra");
        String palabraLineal = entrada.next();
        int indice1 = Lineal.buscar(palabraLineal);
        if (indice1 == -1) {
            System.out.println("No se encontró");
        } else {
            System.out.println("Encontrado en " + indice1);
        }
    }
}
