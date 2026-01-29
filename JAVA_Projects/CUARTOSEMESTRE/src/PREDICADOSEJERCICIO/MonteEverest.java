package PREDICADOSEJERCICIO;

public class MonteEverest {
    private String nombre;
    private String fecha;
    private double edad;
    private String expedicion;
    private String nacionalidad;
    private String causaMuerte;
    private String ubicacion;

    public MonteEverest(String nombre, String fecha, double edad, String expedicion, String nacionalidad, String causaMuerte, String ubicacion) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.edad = edad;
        this.expedicion = expedicion;
        this.nacionalidad = nacionalidad;
        this.causaMuerte = causaMuerte;
        this.ubicacion = ubicacion;
    }

    public String getNombre() {
        return nombre;
    }
    public String getFecha() {
        return fecha;
    }
    public double getEdad() {
        return edad;
    }
    public String getExpedicion() {
        return expedicion;
    }
    public String getNacionalidad() {
        return nacionalidad;
    }
    public String getCausaMuerte() {
        return causaMuerte;
    }
    public String getUbicacion() {
        return ubicacion;
    }

    public String toString() {
        return String.format("%-16s %-16s %-10s %-50s %-20s %-50s %-20s",
                this.nombre.length() > 12 ? this.nombre.substring(0, 12)
                        : this.nombre, this.fecha, this.edad,
                this.expedicion.length() > 12 ?
                        this.expedicion.substring(0, 12) : this.expedicion,
                this.nacionalidad, this.causaMuerte.length() > 12 ?
                        this.causaMuerte.substring(0, 12) : this.causaMuerte, this.ubicacion)
                ;
    }

    public String formatoArchivo() {
        return nombre + "|" + fecha + "|" + edad + "|" + expedicion + "|" + nacionalidad + "|" + causaMuerte + "|" + ubicacion;
    }
}