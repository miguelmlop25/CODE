package ARRAYLIST;

import java.util.ArrayList;

//Este programa demuestra la sustitucion de un elemento
public class ArreyListNombresReemplazar {
    public static void main(String[] args){
        //Crear un Arraylist para contener algunos nombres
        ArrayList<String> nameList=new ArrayList<>();

        //Agregar algunos nombres al Arraylist
        nameList.add("James");
        nameList.add("Catherine");
        nameList.add("Bill");

        //Mostrar los elementos en nameList y sus indices
        for (int index=0; index<nameList.size(); index++){
            System.out.println("Index: " + index + " Name: " + nameList.get(index));
        }

        //Ahora reemplazar el elemento en el indice 1
        nameList.set(1, "Becky");

        System.out.println("Catherine fue reemplazada con Becky. " + "Asi quedaron los elementos.");

        //Mostrar los elementos en nameList y sus índices.
        for(int index=0; index<nameList.size(); index++){
            System.out.println("Index: " + index + " Name: "+ nameList.get(index));
        }
    }
}
