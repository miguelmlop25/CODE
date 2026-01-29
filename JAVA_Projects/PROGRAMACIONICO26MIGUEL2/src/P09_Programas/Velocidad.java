package P09_Programas;

public class Velocidad{
    private double distancia;
    public Velocidad(double distancia1){
        this.distancia=distancia1;
    }
    public void establecerDistancia1(double distancia1) {
        this.distancia = distancia1;
    }
    public double obtenerDistancia1() {
        return this.distancia;
    }
    public double calcularVelocidadEnAire() {
        double tiempo1;
        tiempo1 = distancia / 1100;
        return tiempo1;
    }
    public double calcularVelocidadEnAgua() {
        double tiempo2;
        tiempo2 = distancia / 4900;
        return tiempo2;
    }
    public double calcularVelocidadEnAcero() {
        double tiempo3;
        tiempo3 = distancia / 16400;
        return tiempo3;
    }
}