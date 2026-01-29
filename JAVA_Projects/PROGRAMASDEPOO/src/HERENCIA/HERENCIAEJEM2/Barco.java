package HERENCIA.HERENCIAEJEM2;

public class Barco {
    protected String nombre;
    protected String año;
    //Constructor
    public Barco(String nombre, String año){
        this.nombre=nombre;
        this.año=año;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getNombre(){
        return this.nombre;
    }
    public void setAño(String año){
        this.año=año;
    }
    public String getAño(){
        return this.año;
    }
    public String toString(){
        return "\n\nNombre del barco: " + this.nombre + "\nAño en que se construyó: " + this.año;
    }
}
