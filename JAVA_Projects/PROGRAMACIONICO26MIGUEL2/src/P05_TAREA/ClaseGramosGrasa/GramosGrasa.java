package P05_TAREA.ClaseGramosGrasa;

public class GramosGrasa {
    private double cantidadGramos;
    private double cantidadCaloriasTotal;
    private double caloriasDeGrasa;
    private double porcentajeCaloriasDeGrasa;

    public GramosGrasa(double cantidadGramos1) {
        this.cantidadGramos=cantidadGramos1;
    }
    public void establecerCantidadGramos(double cantidadGramos1) {
        this.cantidadGramos = cantidadGramos1;
    }
    public double obtenerCantidadGramos() {
        return cantidadGramos;
    }
    public void establecerCantidadCaloriasTotal(double cantidadCaloriasTotal1) {
        this.cantidadCaloriasTotal = cantidadCaloriasTotal1;
    }
    public double obtenerCantidadCaloriasTotal() {
        return cantidadCaloriasTotal;
    }
    public double obtenerCaloriasDeGrasa() {
        caloriasDeGrasa = cantidadGramos * 9;
        return caloriasDeGrasa;
    }
    public double obtenerPorcentajeCaloriasDeGrasa() {
        porcentajeCaloriasDeGrasa = caloriasDeGrasa /  cantidadCaloriasTotal * 100.0;
        return porcentajeCaloriasDeGrasa;
    }
}
