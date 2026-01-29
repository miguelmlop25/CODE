package HILOS;

public class HiloArticuloMinoristaPrueba {
    public static void main(String[] args) {
        System.out.println("Lista de Articulos Minoristas");
        Thread ArticuloMinorista = new Thread(new HiloArticuloMinorista());
        ArticuloMinorista.start();
    }
}