package BUSQUEDA.LISTA;

import java.util.Scanner;

public class PruebaBinaria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] listaPalabrasB = Vocabulario.listaOrdenada;
        BusquedaBinaria Binaria = new BusquedaBinaria(listaPalabrasB);
        System.out.println("Dame la palabra");
        String palabraBinaria = entrada.next();
        int indice2 = Binaria.buscar(palabraBinaria);
        if (indice2 == -1) {
            System.out.println("No se encontró");
        } else {
            System.out.println("Encontrado en " + indice2);
        }
    }
}
