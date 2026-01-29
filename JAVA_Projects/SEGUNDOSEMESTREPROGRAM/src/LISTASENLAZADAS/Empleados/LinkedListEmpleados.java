package LISTASENLAZADAS.Empleados;;

public class LinkedListEmpleados {
    private Empleados head;
    private Empleados tail;
    private int length;

    class Empleados{
        String nombre;
        String puesto;
        double salario;
        Empleados next;
    }
    public LinkedListEmpleados(String datoE){
        Empleados newEmpleados = new Empleados();
        head=newEmpleados;
        tail=newEmpleados;
        length=1;
    }
    public LinkedListEmpleados(String nombre, String puesto, double salario){
        Empleados newEmpleados = new Empleados();
        head = newEmpleados;
        tail = newEmpleados;
        length = 1;
    }
    public void printListE() {
        System.out.println("La lista es: ");
        if (isEmpty()) {
            System.out.println("La lista está vacía");
            return;
        }
        System.out.printf("%-20s%-20s%8s%n", "Nombre", "Puesto", "Salario");
        Empleados temp = head;
        while (temp != null) {
            System.out.printf("%-20s%-20s%8.2f%n", temp.nombre, temp.puesto, temp.salario);
            temp = temp.next;
        }
        System.out.println();
    }
    public void sumarE(){
        Empleados temp = head;
        double total=0;
        while (temp != null){
            total = total + temp.salario;
            temp = temp.next;
        }
        System.out.printf("La suma de los salarios es $%.2f%n", total);

    }
    public void append(String nombre, String puesto, double salario){
        Empleados newNodo = new Empleados();
        if(length ==0){
            head = newNodo;
            tail = newNodo;
        } else {
            tail.next = newNodo;
            tail = newNodo;
        }
        length++;
    }
    public boolean isEmpty(){
        if(length == 0) return true;
        else return false;
    }
}
