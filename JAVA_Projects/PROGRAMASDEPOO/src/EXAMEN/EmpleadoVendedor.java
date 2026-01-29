package EXAMEN;

public class EmpleadoVendedor extends Empleado {
    private double montoVendido;
    private double tasaComision;

    public EmpleadoVendedor(String RFC, String apellidos, String nombre, double montoVendido, double tasaComision) {
        super(RFC, apellidos, nombre);
        this.montoVendido = montoVendido;
        this.tasaComision = tasaComision;
    }
    public double calcularIngresos() {
        double ingresos;
        ingresos = montoVendido * tasaComision;
        return ingresos;
    }

    public double calcularBonificacion() {
        double bonificacion;
        if (montoVendido < 1000) {
            System.out.println("No tienes bonificacion");
        }
        if (montoVendido >= 1000 && montoVendido <= 5000) {
            bonificacion = 5 * calcularIngresos() / 100;
            System.out.println("Tu bonificacion es: " + bonificacion);
        }
        if (montoVendido > 5000) {
            bonificacion = 10 * calcularIngresos() / 100;
            System.out.println("Tu bonificacion es: " + bonificacion);
        }
        return calcularBonificacion();
    }

    public double calcularDescuento() {
        double descuento;
        if(calcularIngresos() < 1000){
            descuento = 11 * calcularIngresos() / 100;
            System.out.println("Tu descuento es: "+ descuento);
        }
        else{
            descuento = 15 * calcularIngresos() / 100;
            System.out.println("Tu descuento es: "+ descuento);
        }
        return calcularDescuento();
    }

    public double calcularSueldoNeto() {
        double sueldoNeto = calcularIngresos() + calcularBonificacion() - calcularDescuento();
        System.out.println("El suelto neto es: " + sueldoNeto );
        return sueldoNeto;
    }
}



