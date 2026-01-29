package P05_TAREA.CongelacinYEbullicion;

public class PuntosCongelacion {
    private double temperatura;

    public PuntosCongelacion(double temperatura) {
        this.temperatura = temperatura;
    }
    public void establecerTemperatura(double temperaturaA) {
        this.temperatura = temperaturaA;
    }
    public double obtenerTemperatura() {
        return temperatura;
    }

    //inicio Alcohol
    public String estaEtilCongelado() {
        if (temperatura <= -173)
            return "Verdadero";
        else {
            boolean b = temperatura > -173;
            return "Falso";
        }
    }
    public String obtenerEtilCongelado(){
        return estaEtilCongelado();
    }
    public String estaEtilHirviendo() {
        if (temperatura >= 172 )
            return "Verdadero";
        else {
            boolean b = temperatura < 172;
            return "Falso";
        }
    }
    public String obtenerEtilHirviendo(){
        return estaEtilHirviendo();
    }
    // fin Alcohol


    // inicio Oxigeno
    public String estaOxigenoCongelado() {
        if (temperatura <= -362)
            return "Verdadero";
        else {
            boolean b = temperatura > -362;
            return "Falso";
        }
    }
    public String obtenerOxigenoCongelado(){
        return estaOxigenoCongelado();
    }
    public String estaOxigenoHirviendo() {
        if (temperatura >= -306 )
            return "Verdadero";
        else {
            boolean b = temperatura < -306;
            return "Falso";
        }
    }
    public String obtenerOxigenoHirviendo(){
        return estaOxigenoHirviendo();
    }
    // fin Oxigeno

    // inicio Agua
    public String estaAguaCongelada(){
        if (temperatura <= 32)
            return "Verdadero";
        else {
            boolean b = temperatura >= 32;
            return "Falso";
        }
    }
    public String obtenerAguaCongelada(){
        return estaAguaCongelada();
    }
    public String estaAguaHirviendo(){
        if (temperatura >= 212 )
            return "Verdadero";
        else {
            boolean b = temperatura < 212;
            return "Falso";
        }
    }
    public String obtenerAguaHirviendo(){
        return estaAguaHirviendo();
    }
    // fin Agua
}

