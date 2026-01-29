package EXAMEN2DOPARADIGMAS;

public class ProductoFresco extends Producto {
    private String fechaEnvasado;
    private String paisDeOrigen;
    // listo//
    public ProductoFresco(String fechaCaducidad, String numeroLote, String fechaEnvasado, String paisDeOrigen){
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisDeOrigen = paisDeOrigen;
    }

    public void setFechaEnvasado(String fecha){
        fechaEnvasado = fecha;
    }

    public void setPaisDeOrigen(String pais){
        paisDeOrigen = pais;
    }

    public String getFechaEnvasado(){
        return fechaEnvasado;
    }

    public String getPaisDeOrigen(){
        return paisDeOrigen;
    }

    public void imprimirDatos(){
        mostrarInfoProducto();
        System.out.println("Fecha de envasado: " + getFechaEnvasado());
        System.out.println("Pais de origen: " + getPaisDeOrigen());
    }
}