package ORDENAMIENTO.SELECCION;

public class PruebaOrdenamientoSeleccion{
    public static void main(String args[]) {
        int arreglo []  = new int[100];
        for (int i=1; i<=99; i++){
            arreglo[i]= (int)(Math.random()*95+5);
        }
        OrdenamientoSeleccion seleccion = new OrdenamientoSeleccion(arreglo);
        System.out.println("Arreglo original: ");
        seleccion.imprimir();
        seleccion.ordenar();
        System.out.println("Arreglo ordenado: ");
        seleccion.imprimir();
    }
}




