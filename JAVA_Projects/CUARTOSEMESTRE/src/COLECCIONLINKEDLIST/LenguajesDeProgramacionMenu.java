package COLECCIONLINKEDLIST;

import java.util.LinkedList;

public class LenguajesDeProgramacionMenu {
    static LinkedList<String> listaLenguajesProgramacion = new LinkedList<>();

    public static void main(String[] args){
        System.out.println("Programa elaborado por Miguel Monroy López");

        listaLenguajesProgramacion.add("C++");
        listaLenguajesProgramacion.add("Python");
        listaLenguajesProgramacion.add("Java");
        listaLenguajesProgramacion.add("R");
        listaLenguajesProgramacion.add("C#");

        System.out.println("LENGUAJES DE PROGRAMACIÓN 2023");
        listaLenguajesProgramacion.forEach(lenguajes->{
            System.out.println(lenguajes + "");
        } );
        System.out.println();
        // if-opcion añadir al ultimo
        listaLenguajesProgramacion.add("MM");
        //System.out.println("LinkedList elements: "+ listaLenguajesProgramacion);

        // mostrar elementos
        System.out.println("LENGUAJES DE PROGRAMACIÓN 2023");
        listaLenguajesProgramacion.forEach(lenguajes->{
            System.out.println(lenguajes + "");
        } );

        //
        listaLenguajesProgramacion.addFirst("SS");
        System.out.println(listaLenguajesProgramacion);

    }

}
