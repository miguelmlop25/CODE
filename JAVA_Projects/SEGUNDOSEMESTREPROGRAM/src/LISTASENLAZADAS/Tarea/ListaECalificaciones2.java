package LISTASENLAZADAS.Tarea;

public class ListaECalificaciones2 {
    int contador=0;
    double suma=0;
    double promedio=0;
    private NodoLista P;

    private class NodoLista{
        private double calificacion;
        private NodoLista sig;
        public NodoLista(double califx){
            this.calificacion=califx;
            this.sig=null;
        }
    }
    public void mostrarLista(){
        NodoLista nodoAuxiliar = P;
        System.out.print("P --> ");
        while (nodoAuxiliar != null){
            contador++;
            suma+=nodoAuxiliar.calificacion;
            System.out.print(nodoAuxiliar.calificacion + " --> ");
            nodoAuxiliar = nodoAuxiliar.sig;
        }
        promedio = suma / contador;
        System.out.println("null\n\n" + "EL PROMEDIO ES: " + promedio);
    }
    public void insertarInicio(double valor){
        NodoLista nodoNuevo = new NodoLista(valor);
        nodoNuevo.sig=P;
        P=nodoNuevo;
    }
}
