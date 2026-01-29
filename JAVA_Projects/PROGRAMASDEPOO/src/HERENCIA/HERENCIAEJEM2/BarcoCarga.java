package HERENCIA.HERENCIAEJEM2;

public class BarcoCarga extends Barco {
    private int tonelaje;
    //Conatructor
    public BarcoCarga(String nombre, String año, int tonelaje){
        super(nombre, año);
        this.tonelaje=tonelaje;
    }
    public void setTonelaje(int tonelaje){
        this.tonelaje=tonelaje;
    }
    public int getTonelaje(){
        return this.tonelaje;
    }
    public String toString(){
        return "\n\nNombre del barco: " + this.nombre + "\nCapacidad de carga: " + this.tonelaje + " toneladas";
    }
}
