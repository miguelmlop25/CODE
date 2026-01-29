package EXAMENPARADIGMASD;

import java.text.DecimalFormat;
public abstract class Empleado {

    //Atributos
    private String dni;
    private String apoellidos;
    private String nombres;

    //Constructores
    public Empleado(String dni, String apellidos, String nombres) {
        this.dni = dni;
        this.apoellidos = apoellidos;
        this.nombres = nombres;
    }
    //Encapsulamiento de datos

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setApellidos(String apellidos) {
        this.apoellidos = apoellidos;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDni() {
        return dni;
    }

    public String getApellidos() {
        return apoellidos;
    }

    public String getNombres() {
        return nombres;
    }

    //Metodos adicionales
    public String MostrarInfo (){
        DecimalFormat df=new DecimalFormat ("##0.00");
        return "\nNombres \t\t: " + getNombres() +
                "\nApellidos |t|t: " + getApellidos() +
                "\Dni \t\t: " + getDni()+
                "\nIngresos |t|t: " + df.format(ingresos()) +
                "\nBonificaciones\t\t: " + df.format(bonificaciones ())+
                "\nDescuentos\t\t: " + df.format(descuentos())+
                "\nSueldo Neto: " + df.format(sueldoneto());
    }
    public double sueldoneto()
    {
        return ingresos() + bonificaciones()-descuentos();
    }
    //Metodos abstractos
    public abstract double ingresos();
    public abstract double bonificaciones();
    public abstract double descuentos();
}
    public static void main(String[] args) {
        // TODO code application logic here
    }

}