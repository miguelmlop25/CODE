package BUSQUEDA.LISTA;

public class BusquedaLineal {
    String[] listaPalabras;
    public BusquedaLineal(String[] arreglo){
        this.listaPalabras=arreglo;
    }
    public int buscar(String valorABuscar){
        for(int i=0; i<listaPalabras.length; i++){
            if(listaPalabras[i].compareTo(valorABuscar)==0){
                return i;
            }
        }
        return -1;
    }
}
