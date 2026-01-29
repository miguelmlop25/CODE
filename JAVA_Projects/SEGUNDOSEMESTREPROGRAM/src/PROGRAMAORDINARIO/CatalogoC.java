package PROGRAMAORDINARIO;

import java.util.ArrayList;
import java.util.Iterator;

public class CatalogoC {
    private ArrayList<Computadora> listaComputadoras;

    public CatalogoC () {
        listaComputadoras = new ArrayList <>();
    }
    public void setListaComputadoras (ArrayList <Computadora> lista){
        this.listaComputadoras = lista;
    }
    public ArrayList<Computadora> getListaComputadoras(){
        return listaComputadoras;
    }
    public void insertarComputadora (Computadora Computadorax) {
        listaComputadoras.add(Computadorax);
    }
    public void mostrarComputadora (int indice){
        Computadora aux = listaComputadoras.get(indice);
        System.out.printf("%-8s|%-30s|%-30s|%-30s|%-30s|%-8s\n", "Clave", "Marca", "Modelo", "Nucleos", "Precio", "Disponible");
        System.out.println("--------|------------------------------|------------------------------|------------------------------|-----------");
        System.out.printf("%-8d|%-30s|%-30s|%-30s|$%-30s|%-6.2f\n", aux.getClave(), aux.getMarca(), aux.getModelo(), aux.getNucleos(), aux.getPrecio(), aux.getDisponible());
    }
    public int buscarComputadoraPorClaveSecuencial (int claveABuscar){
        for (int i = 0; i < listaComputadoras.size(); i++){
            if (listaComputadoras.get(i).getClave() == claveABuscar){
                return i;
            }
        }
        return -1;
    }
    public void borrarComputadora (int clave){
        Iterator<Computadora> computadoraIterator = listaComputadoras.iterator();
        while (computadoraIterator.hasNext()) {
            Computadora computadorax = computadoraIterator.next();
            if (clave == computadorax.getClave()){
                computadoraIterator.remove();
            }
        }
    }

    public void cambiarPrecioComputadora(int indice, double nuevoPrecio){
        Computadora ComputadoraAux = listaComputadoras.get(indice);
        ComputadoraAux.setPrecio(nuevoPrecio);
    }
    //**
    public void cambiarModeloComputadora(int indice, String nuevoModelo){
        Computadora ComputadoraAux = listaComputadoras.get(indice);
        ComputadoraAux.setModelo(nuevoModelo);
    }

    //*+

    public int buscarComputadoraPorMarca(String marcaABuscar){ //Búsqueda secuencial
        for (int i = 0; i < listaComputadoras.size(); i++){
            if (listaComputadoras.get(i).getMarca().equals(marcaABuscar)){
                return i;
            }
        }
        return -1;
    }

    public int buscarComputadoraPorClaveBinaria(int claveABuscar){ //Búsqueda binaria
        int bajo = 0;
        int alto = listaComputadoras.size() -1;
        int buscando;
        while (bajo <= alto){
            int mitad = (bajo + alto) / 2;
            buscando = listaComputadoras.get(mitad).getClave();
            if (buscando == claveABuscar){
                return mitad;
            } else if (buscando > claveABuscar){
                alto = mitad -1;
            } else if (buscando < claveABuscar){
                bajo = mitad + 1;
            }
        }
        return -1;
    }

    public void ordenarClaves() { // Ordena por método de burbuja
        Computadora aux;
        int N = listaComputadoras.size();
        for (int i = 0; i <= N -2; i++){
            for (int j = 0; j <= N -2; j++){
                if (listaComputadoras.get(j).getClave() > listaComputadoras.get(j + 1).getClave()){
                    aux = listaComputadoras.get(j);
                    listaComputadoras.set(j, listaComputadoras.get(j + 1));
                    listaComputadoras.set(j + 1, aux);
                }
            }
        }
    }


    public void ordenarPorNucleos(){
        Computadora aux;
        int N = listaComputadoras.size();
        for (int i = 0; i <= N -2; i++){
            for (int j = 0; j <= N -2; j++){
                if (listaComputadoras.get(j).getNucleos() > listaComputadoras.get(j + 1).getNucleos()){
                    aux = listaComputadoras.get(j);
                    listaComputadoras.set(j, listaComputadoras.get(j + 1));
                    listaComputadoras.set(j + 1, aux);
                }
            }
        }
    }

    ///+++++++
    public void precioMasAlto(){

    }
    //++++++


    public void verCatalogo(){
        System.out.printf("%-8s|%-30s|%-30s|%-30s|%-30s|%-8s\n", "Clave", "Marca", "Modelo", "Nucleos", "Precio", "Disponible");
        System.out.println("--------|------------------------------|------------------------------|------------------------------|------------------------------|--------");
        for (Computadora aux : listaComputadoras){
            //aqui si lleva el % según el tipo
            System.out.printf("%-8d|%-30s|%-30s|%-30s|$%-30s|%-6.2f\n", aux.getClave(), aux.getMarca(), aux.getModelo(), aux.getNucleos(), aux.getPrecio(), aux.getDisponible());
        }
    }
}
