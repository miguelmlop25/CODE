package EXAMEN2DOPARADIGMAS;

public class Producto {
    //todos los productos llevan esta informacion en comun
    String fechaCaducidad;
    String numeroLote;
    //listo//
    public Producto(String fechaCaducidad, String numeroLote){
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }

    public void setFechaCaducidad(String fecha){
        fechaCaducidad = fecha;
    }

    public void setNumeroLote(String num){
        numeroLote = num;
    }

    public String getFechaCaducidad(){
        return fechaCaducidad;
    }

    public String getNumeroLote(){
        return numeroLote;
    }

    public void mostrarInfoProducto(){
        System.out.println("Fecha de Caducidad del producto: " + getFechaCaducidad());
        System.out.println("Numero de Lote del producto: " + getNumeroLote());
    }
}