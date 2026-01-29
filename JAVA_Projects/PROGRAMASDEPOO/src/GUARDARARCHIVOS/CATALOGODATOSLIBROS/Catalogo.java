package GUARDARARCHIVOS.CATALOGODATOSLIBROS;

import java.util.ArrayList;
import java.util.Iterator;

public class Catalogo {
    private ArrayList<Libro> listaLibros;

    public Catalogo () {
        listaLibros = new ArrayList <>();
    }
    public void setListaLibros (ArrayList <Libro> lista){
        this.listaLibros = lista;
    }
    public ArrayList<Libro> getListaLibros(){
        return listaLibros;
    }
    public void insertarLibro (Libro Librox) {
        listaLibros.add(Librox);
    }
    public void mostrarLibro (int indice){
        Libro aux = listaLibros.get(indice);
        System.out.printf("%-8s|%-30s|%-30s|%-30s|%-30s|%-8s\n", "Clave", "Nombre libro", "Autor", "Editorial","Cantidad", "Precio");
        System.out.println("--------|------------------------------|------------------------------|------------------------------|------------------------------|-------");
        System.out.printf("%-8d|%-30s|%-30s|%-30s|%-30s|$%-6.2f\n", aux.getClave(), aux.getNombreLibro(), aux.getNombreAutor(),aux.getEditorial(),aux.getCantidad(), aux.getPrecio());
    }
    public int buscarLibroPorClaveSecuencial (int claveABuscar){
        for (int i = 0; i < listaLibros.size(); i++){
            if (listaLibros.get(i).getClave() == claveABuscar){
                return i;
            }
        }
        return -1;
    }
    public void borrarlibro (int clave){
        Iterator<Libro> libroIterator = listaLibros.iterator();
        while (libroIterator.hasNext()) {
            Libro librox = libroIterator.next();
            if (clave == librox.getClave()){
                libroIterator.remove();
            }
        }
    }

    public void cambiarPrecioLibro(int indice, double nuevoPrecio){
        Libro LibroAux = listaLibros.get(indice);
        LibroAux.setPrecio(nuevoPrecio);
    }

    public int buscarLibroPorNombre(String nombreABuscar){ //Búsqueda secuencial
        for (int i = 0; i < listaLibros.size(); i++){
            if (listaLibros.get(i).getNombreLibro().equals(nombreABuscar)){
                return i;
            }
        }
        return -1;
    }
    public int buscarLibroPorClaveBinaria(int claveABuscar){ //Búsqueda binaria
        int bajo = 0;
        int alto = listaLibros.size() -1;
        int buscando;
        while (bajo <= alto){
            int mitad = (bajo + alto) / 2;
            buscando = listaLibros.get(mitad).getClave();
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
        Libro aux;
        int N = listaLibros.size();
        for (int i = 0; i <= N -2; i++){
            for (int j = 0; j <= N -2; j++){
                if (listaLibros.get(j).getClave() > listaLibros.get(j + 1).getClave()){
                    aux = listaLibros.get(j);
                    listaLibros.set(j, listaLibros.get(j + 1));
                    listaLibros.set(j + 1, aux);
                }
            }
        }
    }

    public void ordenarPorPrecios(){
        Libro aux;
        int N = listaLibros.size();
        for (int i = 0; i <= N -2; i++){
            for (int j = 0; j <= N -2; j++){
                if (listaLibros.get(j).getPrecio() > listaLibros.get(j + 1).getPrecio()){
                    aux = listaLibros.get(j);
                    listaLibros.set(j, listaLibros.get(j + 1));
                    listaLibros.set(j + 1, aux);
                }
            }
        }
    }

    public void mostrarTotal(){
        double totalInventario=0;
        for (Libro aux: listaLibros){
            totalInventario += aux.getCantidad()* aux.getPrecio();
        }
        System.out.println(totalInventario);
    }

    public void verCatalogo(){
        System.out.printf("%-8s|%-30s|%-30s|%-30s|%-30s|%-8s\n", "Clave", "Título", "Autor", "Editorial","Cantidad", "Precio");
        System.out.println("--------|------------------------------|------------------------------|------------------------------|------------------------------|--------");
        for (Libro aux : listaLibros){
            //aqui si lleva el % según el tipo
            System.out.printf("%-8d|%-30s|%-30s|%-30s|%-30s|$%-6.2f\n", aux.getClave(), aux.getNombreLibro(), aux.getNombreAutor(),aux.getEditorial(),aux.getCantidad(), aux.getPrecio());
        }
    }
}