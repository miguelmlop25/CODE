package VEINTEFEBRERO;

import java.util.Arrays;
import java.util.LinkedList;

public class UsandoToArray {
    public static void main(String[] args) {
        String[] colores = {"negro", "azul", "amarillo"};
        //
        LinkedList<String> listaColores = new LinkedList<>(Arrays.asList(colores));
        listaColores.addLast("Rojo");
        listaColores.add("Rosa");
        listaColores.add(3, "verde");
        listaColores.addFirst("cyan");

        //
        System.out.println("Valores del linjedList lista colores: ");
        listaColores.forEach(color->{
            System.out.println(color + "");
        } );

        String[] ArregloColores = listaColores.toArray(new String[listaColores.size()]);
        System.out.println("\n");
        System.out.println("Valores del arrewglo ArregloColores: ");
        for (String color : ArregloColores){
            System.out.println(color + "");
        }
    }
}