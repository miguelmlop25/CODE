package PARADIGMAS;

import java.util.Scanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Menu {
    public static void main(String[] args) {
        List<Persona> listaPersonas=new ArrayList<>();
        listaPersonas.add(new Persona("Pedro", "Picapiedra", 40));
        listaPersonas.add(new Persona("Pablo", "Mármol", 39));
        listaPersonas.add(new Persona("Vilma", "De Picapiedra", 35));
        listaPersonas.add(new Persona("Batty", "Mármol",25));
        listaPersonas.add(new Persona("Tony", "Stark",56));

        Scanner entrada = new Scanner(System.in);
        int opcion;
        do {
            menu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("Ordenar por Nombre");
                    Collections.sort(listaPersonas, new ComparadorNombre());
                    System.out.println("Elementos de la lista ordenadas por nombre:");
                    listaPersonas.forEach(persona -> System.out.println(persona));
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Ordenar por Apellido");
                    Collections.sort(listaPersonas, new ComparadorApellido());
                    System.out.println("Elementos de la lista ordenados por apellido:");
                    listaPersonas.forEach(persona -> System.out.println(persona));
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Ordenar por Edad");
                    Collections.sort(listaPersonas, new ComparadorEdad());
                    System.out.println("Elementos de la lista ordenada por edad:");
                    listaPersonas.forEach(persona -> System.out.println(persona));
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida elije otra opción");
                    break;
            }
        } while (opcion != 4);
    }
    private static void menu() {
        System.out.println("MENU PARA IMPLEMEMNTAR EL ORDENAMIENTO");
        System.out.println("Selecciona una opcion");
        System.out.println("1.-Ordenar por Nombre");
        System.out.println("2.-Ordenar por Apellido");
        System.out.println("3.-Ordenar por Edad");
        System.out.println("4.-Salir");
        System.out.println("===============================================");

    }
}
