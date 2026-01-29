package EXAMEN;

public class EmpleadoPermamente extends Empleado{
    private double sueldoBase;
    private double nss;

    public EmpleadoPermamente(String RFC, String apellidos, String nombre, double sueldoBase, double nss){
        super(RFC, apellidos, nombre);
        this.sueldoBase=sueldoBase;
        this.nss=nss;
    }

    public double getSueldoBase(){
        return calcularIngresos();
    }

    public double getDescuento(){
        double afiliacionSefuro;
        afiliacionSefuro = (11 * getSueldoBase() / 100);
        return afiliacionSefuro;
    }

    public double getSueldoNeto(){
        double sueldoNeto;
        sueldoNeto = getSueldoBase() - getDescuento();
        return getSueldoNeto();
    }

    @Override
    public double calcularIngresos() {
        return 0;
    }

    @Override
    public double calcularBonificacion() {
        return 0;
    }

    @Override
    public double calcularDescuento() {
        return 0;
    }

    @Override
    public double calcularSueldoNeto() {
        return 0;
    }
}
