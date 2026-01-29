package ORDENAMIENTO.INSERCION;

import ORDENAMIENTO.ARREGLO.ArregloNumeros;

public class PruebaOrdenamientoInsercion {
    public static void main(String[] args) {
        int[] listaNumeros = ArregloNumeros.listaNumeros;
        OrdenamientoInsercion2 insercionx = new OrdenamientoInsercion2(listaNumeros);
        System.out.println("Arreglo original: ");
        insercionx.imprimir();
        insercionx.ordenar();
        System.out.println("Arreglo ordenado: ");
        insercionx.imprimir();
        insercionx.ordenar();
    }
}