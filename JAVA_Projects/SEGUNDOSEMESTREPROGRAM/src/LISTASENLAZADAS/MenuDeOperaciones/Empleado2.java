package LISTASENLAZADAS.MenuDeOperaciones;

public class Empleado2 {
    private NodoEmpleado head;
    private NodoEmpleado tail;
    private int length;

    class NodoEmpleado{
        String nombre;
        String puesto;
        double salario;
        NodoEmpleado next;

        NodoEmpleado(String n, String p, double s){
            this.nombre = n;
            this.puesto = p;
            this.salario = s;
        }
    }

    public Empleado2(String n, String p, double s){
        NodoEmpleado newNode = new NodoEmpleado(n, p, s);
        head=newNode;
        tail=newNode;
        length=1;
    }

    public void printList(){
        NodoEmpleado temp = head;
        System.out.println("La lista es: ");
        System.out.printf("%-20s%-20s%8s%n", "NOMBRE", "PUESTO", "SALARIO");
        while (temp != null){
            System.out.printf("%-20s%-20s%8.2f%n", temp.nombre, temp.puesto, temp.salario);
            temp = temp.next;
        }
        System.out.println();
    }

    public void getHead(){
        System.out.println("Head: " + head.nombre + head.puesto + head.salario);
    }

    public void getTail(){
        System.out.println("Tail " + tail.nombre + tail.puesto + tail.salario);
    }

    public void getLength(){
        System.out.println("Length: "+ length);
    }

    public void append(String n, String p, double s){
        NodoEmpleado newNode = new NodoEmpleado(n, p, s);
        if(length == 0){
            head=newNode;
            tail=newNode;
        }else{
            tail.next=newNode;
            tail=newNode;
        }
        length++;
    }

    public NodoEmpleado removelast(){
        if(length==0) return null;
        NodoEmpleado temp=head;
        NodoEmpleado pre=head;
        while (temp.next != null){
            pre=temp;
            temp=temp.next;
        }
        tail=pre;
        tail.next=null;
        length--;
        if(length==0){
            head=null;
            tail=null;
        }
        return temp;
    }

    public boolean isEmpty(){
        if(length==0) return true;
        else return false;
    }

    public void prepend(String n, String p, double s){
        NodoEmpleado newNode= new NodoEmpleado(n, p, s);
        if(length==0){
            head=newNode;
            tail=newNode;
        } else{
            newNode.next=head;
            head=newNode;
        }
        length++;
    }

    public NodoEmpleado removeFirst(){
        if(length==0) return null;
        NodoEmpleado temp=head;
        head=head.next;
        temp.next=null;
        length--;
        if(length==0){
            tail=null;
        }
        return temp;
    }

    public int buscar(String valorABuscar){
        NodoEmpleado temp=head;
        int indice=1;
        while (temp != null){
            if(valorABuscar == temp.nombre){
                return indice;
            }
            indice++;
            temp = temp.next;
        }
        return -1;
    }
}
