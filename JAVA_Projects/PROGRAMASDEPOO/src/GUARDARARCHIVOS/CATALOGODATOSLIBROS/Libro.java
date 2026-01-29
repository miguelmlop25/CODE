package GUARDARARCHIVOS.CATALOGODATOSLIBROS;

public class Libro {
    private int clave;
    private String nombreLibro;
    private String nombreAutor;
    public int cantidad;
    private String editorial;
    public double precio;

    public Libro(int clave, String nombreLibro, String nombreAutor, int cantidad, String editorial, double precio){
        this.clave = clave;
        this.nombreLibro = nombreLibro;
        this.nombreAutor = nombreAutor;
        this.cantidad = cantidad;
        this.editorial = editorial;
        this.precio = precio;
    }
    public int getClave() {
        return clave;
    }
    public void setClave(int clave) {
        this.clave=clave;
    }
    public String getNombreLibro(){
        return nombreLibro;
    }
    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }
    public  String getNombreAutor() {
        return nombreAutor;
    }
    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public String getEditorial () {
        return editorial;
    }
    public void setEditorial (String editorial) {
        this.editorial = editorial;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio (double precio) {
        this.precio = precio;
    }
    public String formatoArchivo () {
        return clave + "|" + nombreLibro + "|" + nombreAutor + "|"+ cantidad + "|" + editorial + "|" + precio;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "clave=" + clave +
                ", nombreLibro='" + nombreLibro + '\'' +
                ", nombreAutor='" + nombreAutor + '\'' +
                ", cantidad='" + cantidad + '\'' +
                ", editorial='" + editorial + '\'' +
                ", precio=" + precio +
                '}';
    }
}