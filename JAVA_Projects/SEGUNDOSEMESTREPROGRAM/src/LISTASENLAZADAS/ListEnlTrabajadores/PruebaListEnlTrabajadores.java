package LISTASENLAZADAS.ListEnlTrabajadores;

public class PruebaListEnlTrabajadores {
    public static void main(String[] args){
        String nombre = "Luis";
        String puesto = "Secretario";
        double salario=1000;
        ListaEnlazadaTrabajadores listaT = new ListaEnlazadaTrabajadores(nombre, puesto, salario);
        System.out.println("____________________________________________________");
        listaT.append("Jose", "Jefe", 1000);
        listaT.append("Carolina", "Secretario", 2000);
        listaT.printList();
        listaT.sumar();
    }
}
