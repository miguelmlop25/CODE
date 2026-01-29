package COLECCIONLINKEDLIST;

import javax.swing.*;
import java.util.LinkedList;
import java.util.Scanner;
public class MenuLenguajes {
    static LinkedList<String> listaLenguajesProgramacion = new LinkedList<>();
    public static void main(String[] args) {
        listaLenguajesProgramacion.add("Python");
        listaLenguajesProgramacion.add("Rubick");
        listaLenguajesProgramacion.add("Html");
        listaLenguajesProgramacion.add("C++");
        Scanner entrada = new Scanner(System.in);
        int opcion;
        do {
            menu();
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:
                    listaLenguajesProgramacion.add("SQL");
                    System.out.println(listaLenguajesProgramacion);
                    break;
                case 2:
                    listaLenguajesProgramacion.addLast("CSS");
                    System.out.println(listaLenguajesProgramacion);
                    break;
                case 3:
                    listaLenguajesProgramacion.addFirst("Java");
                    System.out.println(listaLenguajesProgramacion);
                    break;
                case 4:
                    System.out.println(listaLenguajesProgramacion);
                    break;
                case 5:
                    System.out.println("Salir");
                    break;
                default:
                    System.out.println("Opción no válida elije otra opción");
                    break;
            }
        } while (opcion != 5);
    }
    private static void menu() {
        System.out.println("=============================");
        System.out.println("Lemguajes de programacion");
        System.out.println("Selecciona una opcion");
        System.out.println("1 Añadir");
        System.out.println("2 Añadir al final");
        System.out.println("3 Añadir al principio");
        System.out.println("4 Mostrar elementos");
        System.out.println("5 Salir");
        System.out.println("==============================");

    }
}
