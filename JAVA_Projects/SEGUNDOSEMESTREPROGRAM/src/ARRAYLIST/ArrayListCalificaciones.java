package ARRAYLIST;

import java.util.ArrayList;

public class ArrayListCalificaciones {
    public static void main(String[] args){
        ArrayList<Double> listaCalificaciones = new ArrayList<>();
        listaCalificaciones.add(10.0);
        listaCalificaciones.add(9.5);
        listaCalificaciones.add(6.2);
        listaCalificaciones.add(8.1);
        listaCalificaciones.add(7.0);
        listaCalificaciones.add(5.0);

        //Imprimir las calificaciones
        System.out.println("Lista de Calificaciones: ");
        for (Double calificacion:listaCalificaciones){
            System.out.println(calificacion + "\t\t");
        }
        System.out.println();

        //Remover el elemento [1]
        listaCalificaciones.remove(1);
        System.out.println("----------------------------------");

        //Imprimir las calificaciones
        System.out.println("Lista de calificaciones despues de remover el elemento [1]: ");
        for(Double calificacion:listaCalificaciones){
            System.out.println(calificacion + "\t\t");
        }
        System.out.println();
    }
}
