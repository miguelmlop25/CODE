package ORDENAMIENTOTAREA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListEmpleado {
    public static void main(String[] args) {
        List<Empleado> listaEmpleados=new ArrayList<>();
        listaEmpleados.add(new Empleado("Garcia Carlos", 47899, "Contabilidad", "Vicepresidente", 3000));
        listaEmpleados.add(new Empleado("López Juan", 39119, "TI", "Programador", 1500));
        listaEmpleados.add(new Empleado("Morales Carolina", 81774, "Fabricacion", "Ingeniero", 4500));

        listaEmpleados.add(new Empleado("Monroy Miguel", 32546, "Sistemas", "Ingeniero", 5000));
        listaEmpleados.add(new Empleado("Jimenez Daniel", 60880, "Contabilidad", "Administrador", 2300));
        listaEmpleados.add(new Empleado("Hernandez Manuel", 21997, "Contabilidad", "Gerente", 6100));
        listaEmpleados.add(new Empleado("Gonzalez Sergio", 61076, "Manufactura", "Trabajador", 4350));
        listaEmpleados.add(new Empleado("Lopez Luis", 72215, "Sistemas", "DBA", 7200));
        listaEmpleados.add(new Empleado("Perez Alexis", 13900, "TI", "Director", 6900));
        listaEmpleados.add(new Empleado("Cardenas Carlos", 36610, "Sistemas", "Mantenimiento", 9020));
        listaEmpleados.add(new Empleado("Martinez Juan", 40078, "Informatica", "Analista", 5100));
        listaEmpleados.add(new Empleado("Suarez Hugo", 67432, "Sistemas", "Redes", 8000));

        // IMPRIME LOS ELEMENTOS DEL OBJETO LIST
        System.out.println("Elementos desordenados: ");
        listaEmpleados.forEach(empleado -> System.out.println(empleado));
        System.out.println();

        // ORDENAR POR SALARIO
        Collections.sort(listaEmpleados, new ComparadorSalario());
        System.out.println("Elementos de la lista ordenada por salario:");
        listaEmpleados.forEach(empleado -> System.out.println(empleado));
        System.out.println();

        // ORDENAR POR DEPARTAMENTO
        Collections.sort(listaEmpleados, new ComparadorDepartamento());
        System.out.println("Elementos de la lista ordenadas por departamento:");
        listaEmpleados.forEach(empleado -> System.out.println(empleado));
        System.out.println();

        // ORDENAR POR DEPARTAMENTO Y PUESTO
        Collections.sort(listaEmpleados, new ComparadorDepartamentoPuesto());
        System.out.println("Elementos de la lista ordenadas por departamento y puesto:");
        listaEmpleados.forEach(empleado -> System.out.println(empleado));
        System.out.println();

        // ORDENAR POR DEPARTAMENTO Y SALARIO
        Collections.sort(listaEmpleados, new ComparadorDepartamentoSalario());
        System.out.println("Elementos de la lista ordenadas por departamento y salario:");
        listaEmpleados.forEach(empleado -> System.out.println(empleado));
        System.out.println();
    }
}
