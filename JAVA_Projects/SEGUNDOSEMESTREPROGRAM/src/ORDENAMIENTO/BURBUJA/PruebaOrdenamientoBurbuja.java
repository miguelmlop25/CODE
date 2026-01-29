package ORDENAMIENTO.BURBUJA;

import ORDENAMIENTO.ARREGLO.ArregloNumeros;

public class PruebaOrdenamientoBurbuja {
    public static void main(String[] args) {
        int[] listaNumeros = ArregloNumeros.listaNumeros;
        OrdenamientoBurbujaV1 burbuja = new OrdenamientoBurbujaV1(listaNumeros);
        System.out.println("Arreglo original:");
        burbuja.imprimir();
        burbuja.ordenar();
        System.out.println("Arreglo ordenado:");
        burbuja.imprimir();
    }
}