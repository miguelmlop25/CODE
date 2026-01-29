package LISTASENLAZADAS.MenuDeOperaciones;

import java.util.Scanner;

public class PruebaEmpleado {
    static Scanner entrada = new Scanner(System.in);
    public static void main(String[] args){
        int opcion;
        String valorNombre;
        String valorPuesto;
        double valorSalario;

        Empleado2 listaEnlazada = new Empleado2("Miguel", "Director", 4500 );
        do {
            menu();
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    // Meter empleado al principio
                    System.out.println("Ingresa los datos del empleado ");
                    System.out.print("Ingresa el nombre: ");
                    valorNombre = entrada.next();
                    System.out.print("Ingresa el puesto: ");
                    valorPuesto = entrada.next();
                    System.out.print("Ingresa el salario: ");
                    valorSalario = entrada.nextDouble();
                    listaEnlazada.prepend(valorNombre, valorPuesto, valorSalario);
                    listaEnlazada.printList();
                    break;
                case 2:
                    // Meter empleado al final
                    System.out.println("Ingresa los datos del empleado ");
                    System.out.print("Ingresa el nombre: ");
                    valorNombre = entrada.next();
                    System.out.print("Ingresa el puesto: ");
                    valorPuesto = entrada.next();
                    System.out.print("Ingresa el salario: ");
                    valorSalario = entrada.nextDouble();
                    listaEnlazada.append(valorNombre, valorPuesto, valorSalario);
                    listaEnlazada.printList();
                    break;
                case 3:
                    // Mostrar empleados de la lista
                    listaEnlazada.printList();
                    break;
                case 4:
                    // Buscar un empleado a partir de su nombre en la lista
                    System.out.print("ingresa el nombre a buscar: ");
                    valorNombre = entrada.next();
                    int posicion = listaEnlazada.buscar(valorNombre);
                    if(posicion != -1){
                        System.out.println("Trabajador encontrado en el lugar: " + posicion);
                    } else {
                        System.out.println("Trabajador no encontrado!");
                    }
                    break;
                case 5:
                    // Borrar empleado al principio
                    if(!listaEnlazada.isEmpty()){
                        System.out.println("Sale el empleado: " + listaEnlazada.removeFirst().nombre);
                    }else {
                        System.out.println("La lista ya está vacía");
                    }
                    listaEnlazada.printList();
                    break;
                case 6:
                    // Borrar empleado al final
                    if(!listaEnlazada.isEmpty()){
                        System.out.println("Sale el empleado: " + listaEnlazada.removelast().nombre);
                    } else {
                        System.out.println("La lista ya esta vacía");
                    }
                    listaEnlazada.printList();
                    break;
                case 7:
                    // Obtener el número de empleados en la lista
                    System.out.println("Numero total de empleados: ");
                    listaEnlazada.getLength();
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Opcion no valida, escoje otra opción");
                    break;
            }
        } while (opcion != 8);
    }
    public static void menu(){
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Menú Lista de Empleados (ListasEnlazadas)");
        System.out.println("1. Meter empleado al principio");
        System.out.println("2. Meter empleado al final");
        System.out.println("3. Mostrar empleados de la lista");
        System.out.println("4. Buscar un empleado a partir de su nombre en la lista");
        System.out.println("5. Borrar empleado al principio");
        System.out.println("6. Borrar empleado al final");
        System.out.println("7. Obtener el número de empleados en la lista");
        System.out.println("8. Salir");
        System.out.println("Elige una opción: ");
    }
}
