package P03_Clases.Examen.automovil;

public class Automovil {
    private int anioModelo;
    private String marca;
    private int velocidad;
    //cONSTRUCTOR
    public Automovil(int anio, String marcax, int velocidadx){
        this.anioModelo=anio;
        this.marca=marcax;
        this.velocidad=velocidadx;
    }
    public int obtenerAnio(){
        return this.anioModelo;
    }

    public String obtenerMarca(){
        return this.marca;
    }

    public int obtenerVelocidad(){
        return velocidad;
    }

    public void acelerar(){
        velocidad = velocidad + 5;
    }

    public void frenar(){
        velocidad = velocidad - 5;
    }
}
