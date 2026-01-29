package BUSQUEDA.LISTA;

public class BusquedaBinaria {
    String[] listaDePalabras;
    public BusquedaBinaria(String[] arregloEntrante){
        this.listaDePalabras=arregloEntrante;
    }
    public int buscar(String valorABuscarB){
        int bajo = 0;
        int alto = listaDePalabras.length - 1;
        String buscando;
        while (bajo <= alto){
            int mitad = (bajo + alto) / 2;
            buscando = listaDePalabras[mitad];
            if (buscando.compareTo(valorABuscarB)==0){
                return mitad;
            }else if (buscando.compareTo(valorABuscarB)>0){
                alto = mitad - 1;
            }else if(buscando.compareTo(valorABuscarB)<0){
                bajo = mitad + 1;
            }
        }
        return -1;
    }
}
