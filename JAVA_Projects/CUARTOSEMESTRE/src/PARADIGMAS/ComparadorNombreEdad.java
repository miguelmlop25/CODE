package PARADIGMAS;

import java.util.Comparator;

public class ComparadorNombreEdad implements Comparator<Persona>{
    public int compare(Persona persona1, Persona persona2){
        //primero comparamnos el nombre
        if(persona1.getNombre().compareTo(persona2.getNombre()) != 0){
            return persona1.getNombre().compareTo(persona2.getNombre());
        }
        //si los nombrres son iguales entomces comparamos la edad
        if(persona1.getEdad() == persona2.getEdad()){
            return 0;
        } else if (persona1.getEdad() > persona2.getEdad()){
            return 1;
        }else {
            return -1;
        }
    }
}
