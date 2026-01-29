package P03_Clases.ArticuloMinorista;

public class ArticuloMinorista {
    private String descripcion;
    private int unidadesDisponibles;
    private double precio;
    // Constructor
    public ArticuloMinorista(String descripcionA, int unidadesDisponiblesA, double precioA){
      this.descripcion = descripcionA;
      this.unidadesDisponibles= unidadesDisponiblesA;
      this.precio = precioA;
    }
    //
    public void establecerDescripcion(String descripcionA){
        this.descripcion=descripcionA;
    }
    public String obtenerDescripcion(){
        return this.descripcion;
    }
    //
    public void establecerUnidadesDisponibles(int unidadesDisponiblesA){
        this.unidadesDisponibles=unidadesDisponiblesA;
    }
    public int obtenerUnidadesDisponibles(){
        return this.unidadesDisponibles;
    }
    //
    public void establecerPrecio(double precioA){
        this.precio=precioA;
    }
    public double obtenerPrecio(){
        return this.precio;
    }
    //
    public String obtenerDatos(){
        return "" + descripcion + "\t\t\t\t\t" + unidadesDisponibles + "\t\t\t\t\t\t" + precio + "\n";
    }
}
