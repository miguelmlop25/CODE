package BUSQUEDA.LISTA;

import java.util.Scanner;

public class MenuBusqueda {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Miguel Monroy López");
        String[] listaPalabrasL = Vocabulario.listaDesordenada; //Lineal
        String[] listaPalabrasB = Vocabulario.listaOrdenada;    //Binaria
        BusquedaLineal bs = new BusquedaLineal(listaPalabrasL);
        BusquedaBinaria Bb = new BusquedaBinaria(listaPalabrasB);
        int opcion;

        do {
            System.out.println("-----------------------------------------------");
            System.out.println("BUSQUEDA LINEAL Y BINARIA (escoje una opcion)");
            System.out.println("1.- Búsqueda Lineal ");
            System.out.println("2.- Búsqueda Binaria");
            System.out.println("3.- Salir");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Escribe la palabra a buscar");
                    String palabraLineal = entrada.next();
                    int indice1 = bs.buscar(palabraLineal);
                    if (indice1 == -1) {
                    System.out.println("No se encontró");
                    } else {
                    System.out.println("Encontrado en la posición: " + indice1 + ", con busqueda Lineal");
                    }
                    //"letter" "contact" "frequency" "hazard"  "song"
                    break;
                case 2:
                    System.out.println("Escribe la palabra a buscar");
                    String palabraBinaria = entrada.next();
                    int indice2 = Bb.buscar(palabraBinaria);
                    if (indice2 == -1) {
                    System.out.println("No se encontró");
                    } else {
                    System.out.println("Encontrado en la posición: " + indice2 + ", con busqueda Binaria");
                    }
                    // "age" "excellent" "payment" "spirit" "alone"
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion !=3 );
    }
}
