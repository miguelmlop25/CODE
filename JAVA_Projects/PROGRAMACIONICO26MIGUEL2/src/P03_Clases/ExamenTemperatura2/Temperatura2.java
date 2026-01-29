package P03_Clases.ExamenTemperatura2;

public class Temperatura2 {
    private double ftem;
    //CONSTRUCTOR
    public Temperatura2(double f){
        this.ftem = f;
    }
    //
    public void establecerFehrenheit(double f){
        this.ftem = f;
    }
    //
    public double obtenerFahrenheit(){
        return ftem;
    }
    //
    public double obtenerCelsius(){
        return (5.0 / 9) * (ftem -32);
    }
    //
    public double obtenerKelvin(){
        return ((5.0 / 9) * (ftem - 32)) + 273;
    }
}
