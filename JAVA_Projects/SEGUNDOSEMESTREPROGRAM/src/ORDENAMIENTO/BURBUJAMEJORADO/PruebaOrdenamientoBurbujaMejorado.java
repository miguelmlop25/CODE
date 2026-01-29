package ORDENAMIENTO.BURBUJAMEJORADO;

import ORDENAMIENTO.ARREGLO.ArregloNumeros;

public class PruebaOrdenamientoBurbujaMejorado {
    public static void main(String args[]) {
        int[] listaNumeros = ArregloNumeros.listaNumeros;
        OrdenamientoBurbujaMejorado burbujaM = new OrdenamientoBurbujaMejorado(listaNumeros);
        System.out.println("Arreglo desordenado: ");
        burbujaM.imprimir();
        burbujaM.ordenar();
        System.out.println("Arreglo ordenado: ");
        burbujaM.imprimir();
    }
}
