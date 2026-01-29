package ARRAYLIST;

import java.util.ArrayList;

public class ArrayListAsignaturas {
    public static void main (String[] args){
        ArrayList<String> listaAsignaturas=new ArrayList<>();
        listaAsignaturas.add("Cálculo");
        listaAsignaturas.add("Programación II");
        listaAsignaturas.add("Algebra");
        listaAsignaturas.add("Electrónica");

        //Usar un for mejorado para imprimir la lista
        System.out.println("Listan de Asignaturas: ");
        for (String asignatura:listaAsignaturas){
            System.out.println(asignatura);
        }

        System.out.println("----------------------");
        // Usar el método toString de Arraylist
        System.out.println(listaAsignaturas.toString());
    }
}
