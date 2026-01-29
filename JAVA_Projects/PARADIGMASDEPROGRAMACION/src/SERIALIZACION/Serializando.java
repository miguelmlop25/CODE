package SERIALIZACION;

import java.io.*;
import java.util.Date;
import java.util.GregorianCalendar;

public class Serializando {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Administrador jefe = new Administrador("Juan", 800, 2017, 03, 8);
        jefe.setIncentivo(5000);
        Empleado[] personal = new Empleado[3];
        personal[0] = jefe;
        personal[1] = new Empleado("Ana", 25000,2008,10,1);
        personal[2] = new Empleado("Luis", 18000,2012,9,15);

        try{
            //ObjectOutputStream escribiendo_ficheros = new ObjectOutputStream(new FileOutputStream("C:/Users/migue/java_ser/empleado.dat"));
            //escribiendo_ficheros.writeObject(personal);
            //escribiendo_ficheros.close();

            ObjectInputStream recuperando_fichero = new ObjectInputStream(new FileInputStream("C:/Users/migue/java_ser/empleado.dat"));
            Empleado[] personal_recuperado=(Empleado[]) recuperando_fichero.readObject();
            recuperando_fichero.close();

            for(Empleado e : personal_recuperado){
                System.out.println(e);

            }
        }catch (Exception e){

        }


    }

}

class Empleado implements Serializable {
    private static final long serialVersionUID=1L;

    String nombre;
    double sueldos;
    Date fechaContrato;
    public Empleado(String n, double s, int agno, int mes, int dia){
        nombre = n;
        sueldos = s;
        GregorianCalendar calendario = new GregorianCalendar(agno, mes-1, dia);
        fechaContrato = calendario.getTime();
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getSueldo() {
        return sueldos;
    }
    public void setSueldo(double sueldo) {
        this.sueldos = sueldo;
    }
    public Date getFechaContrato() {
        return fechaContrato;
    }
    public void setFechaContrato(Date fechaContrato) {
        this.fechaContrato = fechaContrato;
    }
    public void SubirSueldo(double porcentaje){
        double aumento = sueldos*porcentaje/100;
        sueldos+=aumento;
    }
    public String toString(){
        return "Nombre = " + nombre + " ,sueldo = " + sueldos + " , fecha de contrato: " + fechaContrato;
    }

}


class Administrador extends Empleado{
    private static final long serialVersionUID=1L;

    private double incentivo;
    public Administrador(String n, double s, int agno, int mes, int dia){
        super(n,s,agno,mes,dia);
        incentivo = 0;
    }
    public double getSueldo() {
        double sueldoBase = super.getSueldo();
        return sueldoBase+incentivo;
    }
    public void setIncentivo(double incentivo) {
        this.incentivo = incentivo;
    }
    public String toString(){
        return super.toString()+ " Incentivo = " + incentivo;
    }
}