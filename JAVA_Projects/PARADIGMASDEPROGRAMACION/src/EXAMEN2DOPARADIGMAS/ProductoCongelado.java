package EXAMEN2DOPARADIGMAS;

public class ProductoCongelado extends Producto{
    private String fechaEnvasa;
    private String paisOrigen;
    private double tempCongelacionRecomendada;

    //listo
    public ProductoCongelado(String fechaCaducidad, String numeroLote, String fechaEnvasa, String paisOrigen) {
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasa=fechaCaducidad;
        this.paisOrigen=paisOrigen;
        this.tempCongelacionRecomendada=tempCongelacionRecomendada;;
    }

    public void setTemperaturaRecomendada(double temperatura){
        tempCongelacionRecomendada = temperatura;
    }

    public double getTemperaturaRecomendada(){
        return tempCongelacionRecomendada;
    }
    public String getFechaEnvasa() {
        return fechaEnvasa;
    }

    public void setFechaEnvasa(String fechaEnvasa) {
        this.fechaEnvasa = fechaEnvasa;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }


    public void imprimirDatos(){
        mostrarInfoProducto();
        System.out.println("Fecha Envasado: " + getFechaEnvasa());
        System.out.println("Pais de origen: " + getPaisOrigen());
        System.out.println("Temperatura Recomendada: " + getTemperaturaRecomendada());
    }
}
