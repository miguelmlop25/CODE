package LISTASENLAZADAS.Tarea;

public class ListaECalificaciones {
    public static void main(String[] args) {
        int contador=0;
        double suma=0;
        double promedio=0;

        //Calificaciones
        Nodo2 primero = new Nodo2(3.2);
        Nodo2 segundo = new Nodo2(10.0);
        Nodo2 tercero = new Nodo2(6.7);
        Nodo2 cuarto = new Nodo2(5.1);
        Nodo2 quinto = new Nodo2(4.6);
        Nodo2 sexto = new Nodo2(7.8);
        Nodo2 septimo = new Nodo2(8.2);
        Nodo2 octavo = new Nodo2(7.5);
        Nodo2 noveno = new Nodo2(5.8);
        Nodo2 decimo = new Nodo2(8.7);

        //Enlazar
        primero.siguiente = segundo;
        segundo.siguiente = tercero;
        tercero.siguiente = cuarto;
        cuarto.siguiente = quinto;
        quinto.siguiente = sexto;
        sexto.siguiente = septimo;
        septimo.siguiente = octavo;
        octavo.siguiente = noveno;
        noveno.siguiente = decimo;

        //Crear variable auxiliar
        System.out.println("Calificaiones");
        Nodo2 aux = primero;
        System.out.print("head--> ");
        while (aux != null) {
            contador++;
            suma+=aux.dato;
            System.out.print(aux.dato + " --> ");
            aux = aux.siguiente;
        }
        System.out.println("null\n");

        //Obtener suma y promedio
        promedio = suma / contador;
        System.out.println("Número de calificaiones: " + contador);
        System.out.println("La suma total de las calificaciones es: " + suma +"\n");
        System.out.println("EL PROMEDIO ES: " + promedio);
    }
}

