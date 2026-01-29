package EXAMEN;

public abstract class Empleado {
    private String RFC;
    private String apellidos;
    private String nombre;


    public Empleado(String RFC, String apellidos, String nombre){
        this.RFC=RFC;
        this.apellidos=apellidos;
        this.nombre=nombre;

    }
    public String getRFC(){
        return RFC;
    }
    public String getApellidos(){
        return apellidos;
    }
    public String getNombre(){
        return nombre;
    }

    public abstract double calcularIngresos();
    public abstract double calcularBonificacion();
    public abstract double calcularDescuento();
    public abstract double calcularSueldoNeto();
}
