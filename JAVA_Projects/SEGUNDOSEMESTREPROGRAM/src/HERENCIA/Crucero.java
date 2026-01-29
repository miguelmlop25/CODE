package HERENCIA;

public class Crucero extends Barco {
    private int pasajeros;
    //Constructor
    public Crucero(String nombre, String año, int pasajeros) {
        super(nombre, año);
        this.pasajeros = pasajeros;
        }
        public void setPasajeros(int pasajeros){
            this.pasajeros=pasajeros;
        }
        public int getPasajeros(){
            return this.pasajeros;
        }
        public String toString(){
            return "\n\nNombre del barco: " + this.nombre + "\nNúmero de pasajeros: " + this.pasajeros;
        }
}
