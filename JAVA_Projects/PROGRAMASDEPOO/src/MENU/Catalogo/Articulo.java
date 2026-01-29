package MENU.Catalogo;

public class Articulo {
    private int clave;
    private String nombreArticulo;
    private double precio;

    public Articulo(int clave, String nombreArticulo, double precio) {
        this.clave = clave;
        this.nombreArticulo = nombreArticulo;
        this.precio = precio;
    }
    public int getclave() {
        return clave;
    }
    public void setclave(int clave) {
        this.clave = clave;
    }
    public String getNombreArticulo() {
        return nombreArticulo;
    }
    public void setNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = nombreArticulo;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String formatoArchivo() {
        return clave + " " + nombreArticulo + "|" + precio;
    }
    @Override
    public String toString() {
        return "Cancion{" +
                "clave=" + clave +
                ", nombreArticulo='" + nombreArticulo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
