package VEINTEFEBRERO;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class PruebaList {

    public static void main(String[] args) {

// Agrega varios colores a listal
        LinkedList<String> lista1 = new LinkedList<>();
        lista1.add("negro");
        lista1.add("amarillo");
        lista1.add("verde");
        lista1.add("azul");
        lista1.add("violeta");
        lista1.add("naranja");

// Agrega varios colores a lista2
        LinkedList<String> lista2 = new LinkedList<>();
        lista2.add("cafe");
        lista2.add("rosa");
        lista2.add("negro");
        lista2.add("azul");
        lista2.add("verde");
        lista2.add("morado");

//Concatenar las 2 Listas
        lista1.addAll(lista2);

//Libera los recursos de lista2
        lista2 = null;
        imprimirLista(lista1);

// convierte cada elemento de listal a mayúsculas
        convertirCadenasAMayusculas(lista1);
        imprimirLista(lista1); // imprime los elementos de Listal

        System.out.printf("%nEliminando elementos 4 a 6...");
        eliminarElementos(lista1, 4, 7); // elimina los elementos 4 a 6 de la Lista
        imprimirLista(lista1); // imprime los elementos de Listal
        imprimirListaInversa(lista1); // imprime la Lista en orden inverso

    }// fin de main

    private static void imprimirLista(LinkedList<String> lista) {
        System.out.printf("%nlista:%n");
        for (String color : lista) {

            System.out.printf("%s ", color);
        }
        System.out.println();
    }//Fin de imprimir lista

    // Localiza los objetos string y los convierte a mayúsculas
    private static void convertirCadenasAMayusculas(LinkedList<String> lista) {
        ListIterator<String> iterator = lista.listIterator();
        while (iterator.hasNext()) {
            String color = iterator.next(); //obtiene el elemento
            iterator.set(color.toUpperCase()); // Convierte a mayúsculas
        }
    }   // fin de convertirCadenasAMayusculas

    // obtener una sublista y utilizar el método clear para eliminar los elementos de la misma
    private static void eliminarElementos(List<String> lista, int inicio, int fin) {
        lista.subList(inicio, fin).clear(); // elimina los elementos

    }
//Imprime la lista inversa

    private static void imprimirListaInversa(List<String> lista) {
        ListIterator<String> iterador = lista.listIterator(lista.size());
        System.out.printf("%nLista inversa:%n");
        while (iterador.hasPrevious()) {
            System.out.printf("%s ", iterador.previous());
        }

    }
}