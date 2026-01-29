package PROGRAMAORDINARIO;

public class Computadora{
    private int clave;
    private String marca;
    private String modelo;
    public int nucleos;
    public double precio;
    public boolean disponible;

    public Computadora(int clave, String marca, String modelo, int nucleos, double precio, boolean disponible){
        this.clave = clave;
        this.marca = marca;
        this.modelo = modelo;
        this.nucleos = nucleos;
        this.precio = precio;
        this.disponible = disponible;
    }
    public int getClave() {
        return clave;
    }
    public void setClave(int clave) {
        this.clave=clave;
    }
    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public  String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getNucleos() {
        return nucleos;
    }
    public void setNucleos(int nucleos) {
        this.nucleos = nucleos;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio (double precio) {
        this.precio = precio;
    }
    public boolean getDisponible() {
        if(disponible==true){
            System.out.print("Disponible");
        }
        else {
            System.out.print("No disponible");
        }
        return disponible;
    }

    public void setDisponible (boolean disponible) {
        this.disponible = disponible;
    }


    public String formatoArchivo () {
        return clave + "|" + marca + "|" + modelo + "|"+ nucleos + "|" + precio + "|" + disponible;
    }

    @Override
    public String toString() {
        return "Computadora{" +
                "clave=" + clave +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", nucleos='" + nucleos + '\'' +
                ", precio='" + precio + '\'' +
                ", cantidad='" + disponible +
                '}';
    }
}