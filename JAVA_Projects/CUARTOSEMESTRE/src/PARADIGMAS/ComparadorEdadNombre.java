package PARADIGMAS;

import java.util.Comparator;

public class ComparadorEdadNombre implements Comparator<Persona>{
    public int compare(Persona persona1, Persona persona2){
        //primero vamos a comparar lña edad
        if(persona1.getEdad() > persona2.getEdad()){
            return 1;
        }
        else if (persona1.getEdad() < persona2.getEdad()){
            return -1;
        }
        // si las edades son iguales entonces comparar el nombre
        return persona1.getNombre().compareTo(persona2.getNombre());

        // si los nombres son iguales entonces comparar la edad

    }


}
