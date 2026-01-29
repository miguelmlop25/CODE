package ORDENAMIENTOTAREA;

import java.util.Comparator;

public class ComparadorDepartamentoPuesto implements Comparator<Empleado> {
    public int compare(Empleado empleado1, Empleado empleado2) {
        // Primero comparamos el Departamento
        if (empleado1.getDepartamento().compareTo(empleado2.getDepartamento()) != 0) {
            return empleado1.getDepartamento().compareTo(empleado2.getDepartamento());
        }
        // Si los Departamentos son iguales entonces comparamos el Puesto
        return empleado1.getPuesto().compareTo(empleado2.getPuesto());
    }
}
