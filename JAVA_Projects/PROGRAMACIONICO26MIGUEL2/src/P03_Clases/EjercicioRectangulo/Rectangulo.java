package P03_Clases.EjercicioRectangulo;

public class Rectangulo {
    private double longitud;
    private double anchura;

    public void establecerLongitud(double longR){
        this.longitud=longR;
    }
    public double obtenerLongitud(){
        return this.longitud;
    }
    // Ejercicio; poner los metodos establecer y obtener para anchura

    public void establecerAnchura(double anchuraR){
        this.anchura=anchuraR;
    }
    public double obtenerAnchura(){
        return this.anchura;
    }

    public double obtenerArea(){
        return longitud * anchura;
    }

}
