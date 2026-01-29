package P03_Clases.EXamenTemperatura;

public class Temperatura {
    private double ftem;

    // Constructor
    public Temperatura(double Fahrenheit){
        this.ftem = Fahrenheit;
    }
    public void establecerFahrenheit(double Farenheit){
        this.ftem = Farenheit;
    }
    public double obtenerFahrenheit(){
        return ftem;
    }
    public double obtenerCelsius(){
        double obtenerCelsius;
        obtenerCelsius = (0.5) * (ftem - 32);
        return obtenerCelsius;
    }
    public double obtenerKelvin(){
        double obtenerKelvin;
        obtenerKelvin = ((0.5) * (ftem - 32)) + 273;
        return obtenerKelvin;
    }
}
