package TAREASTREAMS;

import java.util.List;
import java.util.stream.Collectors;

public class MainEmpleados {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        ArchivoEmpleados archivox = new ArchivoEmpleados("empleados.txt");
        archivox.crearArchivo();
        List<Empleado> empleados = archivox.leerDeArchivo();
        // How do you print the list of books
        System.out.println("Empleado list");
        empleados.forEach(System.out::println);
        imprimirLinea();

        // 1.-
        // Mostrar los empleados cuyo apellido es Vázquez
        List<Empleado> apellidoVazquez = empleados.stream()
                .filter(empleado -> empleado.getApellidoPaterno().equalsIgnoreCase("Vázquez"))
                .collect(Collectors.toList());
        System.out.println("Lista de empleados cuyo apellido es Vázquez");
        apellidoVazquez.forEach(empleado -> System.out.println(empleado));
        imprimirLinea();

        // 2.-
        // Suma de todos los salarios de los empleados con el método sum
        double sumaSalario = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .sum();
        System.out.printf("La suma de todos los salarios es de: %.2f", sumaSalario);
        imprimirLinea();

        // 3 PENDIENTE
        double sumSalario10000 = empleados.stream()
                .filter(empleado -> empleado.getSalario() >= 10000)
                .mapToDouble(Empleado::getSalario)
                .sum();
        System.out.printf("Suma de todos los salarios de los empleados cuyo salario sea" + " mayor o igual a $10,000 es de: %.2f", sumSalario10000);
        imprimirLinea();

        // 4.-
        // Mostrar los nombres y apellidos de los empleados cuyo departamento sea Marketing
        List<Empleado> nombreYapellido = empleados.stream()
                .filter(empleado -> empleado.getDepartamento().equals("Marketing"))
                .collect(Collectors.toList());
        System.out.println("Empleados cuyo departamento es marketing");
        nombreYapellido.forEach(empleado -> System.out.println(empleado.getPrimerNombre() + " " + empleado.getApellidoPaterno()));
        imprimirLinea();


        // 5.-
        // Mostrar el salario mas alto de los que trabajan en TI
        double maxSalario = empleados.stream()
                .filter(empleado -> empleado.getDepartamento().equalsIgnoreCase("TI"))
                .mapToDouble(empleado -> empleado.getSalario())
                .max().getAsDouble();
        System.out.printf("El salario mas alto de los que trabajan en TI es: %.2f", maxSalario);
        imprimirLinea();

        // 6 PENDIENTE
        // Mostrar el numero de empleados que hay en ventas
        long numEmpleadosV = empleados.stream()
                .filter(empleado -> empleado.getDepartamento().equals("Ventas"))
                .count();
        System.out.printf("El número de empleados que hay en ventas es: %.2d", numEmpleadosV);
        imprimirLinea();
    }

    public static void imprimirLinea() {
        System.out.println();
        System.out.println("----------------------------------------------------------");
    }
}