package P05_TAREA.ProveedorServicios;

public class ProveedorServicios {
    private double min;
    // Constructor
    public ProveedorServicios(double min1) {
        this.min=min1;
    }

    public void establecerMin(double min1) {
        this.min = min1;
    }
    public double obtenerMin() {
        return min;
    }
    public double obtenerPaqueteA() {
        double obtenerPaqueteA;
        obtenerPaqueteA = (39.99) + (min * 0.45);
        return obtenerPaqueteA;
    }
    public double obtenerPaqueteB() {
        double obtenerPaqueteB;
        obtenerPaqueteB = (59.99)  + (min * 0.40);
        return obtenerPaqueteB;
    }
}
