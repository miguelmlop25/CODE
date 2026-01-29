package P05_TAREA.VelocidadDelSonido;

public class VelocidadSonido {
    private double distancia;

    public VelocidadSonido(double distanciaA){
        this.distancia=distanciaA;
    }
    public void establecerDistanciaA(double distanciaA) {
        this.distancia = distanciaA;
    }
    public double obtenerDistanciaA() {
        return this.distancia;
    }
    public double calcularVelocidadEnAire() {
        double calcularVelocidadEnAire;
        calcularVelocidadEnAire = distancia / 1100;
        return calcularVelocidadEnAire;
    }
    public double calcularVelocidadEnAgua() {
        double calcularVelocidadEnAgua;
        calcularVelocidadEnAgua = distancia / 4900;
        return calcularVelocidadEnAgua;
    }
    public double calcularVelocidadEnAcero() {
        double calcularVelocidadEnAcero;
        calcularVelocidadEnAcero = distancia / 16400;
        return calcularVelocidadEnAcero;
    }
}
