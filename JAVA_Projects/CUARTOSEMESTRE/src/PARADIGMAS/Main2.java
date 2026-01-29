package PARADIGMAS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        List<Persona> listaPersonas=new ArrayList<>();
        listaPersonas.add(new Persona("Pedro", "Picapiedra", 40));
        listaPersonas.add(new Persona("Pablo", "Mármol", 39));
        listaPersonas.add(new Persona("Vilma", "De Picapiedra", 35));
        listaPersonas.add(new Persona("Betty", "Mármol",25));
        listaPersonas.add(new Persona("Tony", "Stark",56));
        listaPersonas.add(new Persona("Bella", "Stark",56));
        listaPersonas.add(new Persona("Bella", "Stark",12));


        //imprime los lementos del objeto List
        System.out.println("Elementos desordenados: ");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();

        //ordenamos por edad
        Collections.sort(listaPersonas, new ComparadorEdad());
        System.out.println("Elementos de la lista ordenada por edad:");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();

        //ordenamos por nombre
        Collections.sort(listaPersonas, new ComparadorNombre());
        System.out.println("Elementos de la lista ordenadas por nombre:");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();

        //ordenamos por apellido
        Collections.sort(listaPersonas, new ComparadorApellido());
        System.out.println("Elementos de la lista ordenados por apellido:");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();


        //ordenamos por edad y nombre
        Collections.sort(listaPersonas, new ComparadorEdadNombre());
        System.out.println("Elementos de la lista ordenadas por edad y nombre:");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();

        //ordenamos por nombre y edad
        Collections.sort(listaPersonas, new ComparadorNombreEdad());
        System.out.println("Elementos de la lista ordenadas por nombre y edad:");
        listaPersonas.forEach(persona -> System.out.println(persona));
        System.out.println();
    }
}
