package TAREA_EXTRA;

import java.util.ArrayList;
import java.util.Scanner;
import static java.util.Collections.sort;

public class ArrayListMenu {
    private static ArrayList<String> listaAsignaturas = new ArrayList<>();
    private static Scanner entrada = new Scanner(System.in);
    static ArchivoCadenas archivo;
    public static void main(String[] args){
        archivo = new ArchivoCadenas("salida.txt");
        listaAsignaturas = archivo.LeerArchivo();
        sort(listaAsignaturas);
        mostrarListaAsignaturas();
        int opcion, indice;
        String nombreA;
        do {
            menu();
            opcion = entrada.nextInt();
            switch (opcion){
                case 1:
                    System.out.print("Dime el nombre de la Asignatura: ");
                    nombreA = entrada.next();
                    meterAsignaturas(nombreA);
                    archivo.EscribirEnArchivo(listaAsignaturas);
                    break;
                case 2:
                    sort(listaAsignaturas);
                    mostrarListaAsignaturas();
                    break;
                case 3:
                    System.out.println("Dame el nombre de la Asignatura a buscar: ");
                    nombreA = entrada.next();
                    indice = buscarAsignatura(nombreA);
                    if (indice != -1){
                        System.out.println("Encontrado en la posición " + indice);
                    } else{
                        System.out.println("No Encontrado");
                    }
                    break;
                case 4:
                    sort(listaAsignaturas);
                    mostrarListaAsignaturas();
                    System.out.print("Dame el nombre de la Asignatura a borrar: ");
                    nombreA = entrada.next();
                    indice = buscarAsignatura(nombreA);
                    if (indice != -1){
                        listaAsignaturas.remove(indice);
                        archivo.EscribirEnArchivo(listaAsignaturas);
                        System.out.println("Asignatura Eliminada");
                    }else{
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:
                    sort(listaAsignaturas);
                    mostrarListaAsignaturas();
                    System.out.print("Dame el nombre de la Asignatura a cambiar: ");
                    nombreA = entrada.next();
                    indice = buscarAsignatura(nombreA);
                    if (indice != -1){
                        System.out.println("Dame nuevo nombre de la Asignatura: ");
                        nombreA= entrada.next();
                        listaAsignaturas.set(indice, nombreA);
                        archivo.EscribirEnArchivo(listaAsignaturas);
                        System.out.println("Nombre cambiado");
                    }else{
                        System.out.println("No encontrado");
                    }
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("No válido");
                    break;
            }
        } while (opcion != 6);
    }

    private static void menu() {
        System.out.println("------------------------------------------------------");
        System.out.println("Uso de ArrayList para una lista de Asignaturas");
        System.out.println("1.- Añadir una asignatura a la lista");
        System.out.println("2.- Mostrar Asignaturas");
        System.out.println("3.- Buscar una Asignatura");
        System.out.println("4.- Borrar una asignatura");
        System.out.println("5.- Cambiar una Asignatura");
        System.out.println("6.- Salir");
        System.out.println("Elige tu opción");
    }

    private static void meterAsignaturas(String nombreAsignatura){
        listaAsignaturas.add(nombreAsignatura);
    }

    private static void mostrarListaAsignaturas(){
        System.out.println("Lista de Asignaturas: ");

        for(String asignatura : listaAsignaturas){
            System.out.println(asignatura + " ");
        }
        System.out.println();
    }
    private static int buscarAsignatura(String nombreAsignatura){
        for (int index = 0; index < listaAsignaturas.size(); index ++){
            if (nombreAsignatura.equals(listaAsignaturas.get(index)));
            return index;
        }
        return -1;
    }
}



