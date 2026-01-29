package LISTASENLAZADAS.Empleados;

import java.util.Scanner;

public class PruebaLinkedListEmpleados {
    public static void main(String[] args) {
        String nombre = "Miguel ";
        String puesto = "Secretario";
        double salario = 2500;
        LinkedListEmpleados ListaEmpleados = new LinkedListEmpleados(nombre, puesto, salario);
        System.out.println("\033[34m  LISTA DE EMPLEADOS");
        ListaEmpleados.append("Carlos", "Jefe", 1000);
        ListaEmpleados.append("Juan", "Secretario", 2000);
        ListaEmpleados.append("Guillermo", "Secretario auxiliar", 1700);
        ListaEmpleados.append("Armando", "Secretario general", 2200);
        ListaEmpleados.append("Alexis", "Supervisor", 3000);
        ListaEmpleados.append("Hector", "Jefe de área", 2800);
        ListaEmpleados.append("César", "Director", 3200);

        //ListaEmpleados.printListE();  //imprimir lista
        //ListaEmpleados.sumarE();   // sumar salario
        Scanner entrada = new Scanner(System.in);
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Menú de lista enlazada Empleados");
        System.out.println("1. Meter empleado al principio");
        System.out.println("2. Meter empleado al final");
        System.out.println("3. Mostrar empleados de la lista");
        System.out.println("4. Buscar un empleado a partir de su nombre en la lista");
        System.out.println("5. Borrar empleado al principio");
        System.out.println("6. Borrar empleado al final");
        System.out.println("7. Obtener el número de empleados en la lista");
        System.out.println("8. Salir");
        System.out.println("Elige una opción del menú");

        int opcion;
        String datoN, datoP;
        double datoS;

        do {
            opcion= entrada.nextInt();
            switch (opcion){
                case 1:
                    // inserta nodos al principio
                    System.out.print("Dame dato a ingresar: ");
                    datoN = entrada.next();
                    datoP = entrada.next();
                    datoS = entrada.nextInt();
                    ListaEmpleados.printListE();
                    break;
                case 2:
                    break;
                case 3:
                    ListaEmpleados.printListE();
                    System.out.println();
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
            }
        }while (opcion !=8);

    }
}
