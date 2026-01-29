package MENU.Catalogo;

import java.util.ArrayList;
import java.util.Iterator;

public class Catalogo {
    private ArrayList<Articulo> listaArticulos;

    public Catalogo() {
        listaArticulos = new ArrayList<>();
    }
    public void setlistaArticuloa(ArrayList<Articulo> lista) {
        this.listaArticulos = lista;
    }
    public ArrayList<Articulo> getListaArticulos() {
        return listaArticulos;
    }
    public void insertarArticulo(Articulo articulox) {
        listaArticulos.add(articulox);
    }
    public void mostrarArticulo(int indice) {
        Articulo aux = listaArticulos.get(indice);
        System.out.printf("%-8s|%-30s|%-30s|%-8s\n",
                "Clave", "Nombre Articulo", "Precio");
        System.out.println("---------|----------------------------------------------¬| " +
                "----------------------------------------");
        System.out.printf("%-8d|%-30s| %-30s|$%-6.2f\n",
                aux.getclave(), aux.getNombreArticulo(), aux.getPrecio());
    }
    public int buscarArticuloPorclaveSecuencial(int claveABuscar) { // Búsqueda secuencial
        for (int i = 0; i < listaArticulos.size(); i++) {
            if (listaArticulos.get(i).getclave() == claveABuscar) {
                return i;
            }
        }
        return -1;
    }
    public void borrarArticulo(int clave) {
        Iterator<Articulo> articuloIterator = listaArticulos.iterator();
        while (articuloIterator.hasNext()) {
            Articulo articulox = articuloIterator.next();
            if (clave == articulox.getclave()) {
                articuloIterator.remove();
            }
        }
    }
    public void verCatalogo () {
        System.out.printf("%-8s|%-30s|%-30s|\n",
                "Clave", "Nombre Articulo", "Precio");
        System.out.println("----------------------------------------------------------------------------------------");
        for (Articulo aux : listaArticulos) {
            //aqui si lleva el % según el tipo
            System.out.printf("%-8d|%-30s|%-30s|\n",
                    aux.getclave(), aux.getNombreArticulo(), aux.getPrecio());
        }
    }
}