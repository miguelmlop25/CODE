package ORDENAMIENTOTAREA;

import java.util.Comparator;

public class ComparadorDepartamentoSalario implements Comparator<Empleado> {
    public int compare(Empleado empleado1, Empleado empleado2){
        // primero comparamos el Departamento
        if(empleado1.getDepartamento().compareTo(empleado2.getDepartamento()) !=0){
            return empleado1.getDepartamento().compareTo(empleado2.getDepartamento());
        }
        // Si los departamentos son iguales entonces comparamos el Salario
        if(empleado1.getSalario() == empleado2.getSalario()){
            return 0;
        }else if(empleado1.getSalario() > empleado2.getSalario()){
            return 1;
        }else {
            return -1;
        }
    }
}
