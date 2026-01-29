package ORDENAMIENTOTAREA;

import java.util.Comparator;

public class ComparadorDepartamento implements Comparator<Empleado> {
    public int compare(Empleado empleado1, Empleado empleado2){
        return empleado1.getDepartamento().compareTo(empleado2.getDepartamento());
    }
}
