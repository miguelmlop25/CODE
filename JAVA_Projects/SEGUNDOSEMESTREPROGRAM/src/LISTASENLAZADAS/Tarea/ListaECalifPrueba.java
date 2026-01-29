package LISTASENLAZADAS.Tarea;

public class ListaECalifPrueba {
    public static void main(String[] args){
        System.out.println("Calificaiones");
        ListaECalificaciones2 listaApellidos = new ListaECalificaciones2();
        listaApellidos.insertarInicio(8.7);
        listaApellidos.insertarInicio(5.8);
        listaApellidos.insertarInicio(7.5);
        listaApellidos.insertarInicio(8.2);
        listaApellidos.insertarInicio(7.8);
        listaApellidos.insertarInicio(4.6);
        listaApellidos.insertarInicio(5.1);
        listaApellidos.insertarInicio(6.7);
        listaApellidos.insertarInicio(10.0);
        listaApellidos.insertarInicio(3.2);
        listaApellidos.mostrarLista();
    }
}
