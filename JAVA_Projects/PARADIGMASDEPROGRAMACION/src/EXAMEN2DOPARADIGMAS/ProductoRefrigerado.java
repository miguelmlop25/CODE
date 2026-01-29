package EXAMEN2DOPARADIGMAS;

public class ProductoRefrigerado extends Producto{
    private String codigoSupervAliment;
    private String fechaEnvasado;
    private String tempRecomendada;
    private String paisOrigen;
    //listo
    public ProductoRefrigerado(String fechaCaducidad, String numeroLote, String codigoSupervAliment, String fechaEnvasado, String tempRecomendada, String paisOrigen){
        super(fechaCaducidad, numeroLote);
        this.codigoSupervAliment=codigoSupervAliment;
        this.fechaEnvasado=fechaEnvasado;
        this.tempRecomendada=tempRecomendada;
        this.paisOrigen=paisOrigen;
    }

    public void setcodigoSupervAliment(String codigo){
        codigoSupervAliment = codigo;
    }
    public String getcodigoSupervAliment(){
        return codigoSupervAliment;
    }

    public String getFechaEnvasado() {
        return fechaEnvasado;
    }
    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getTempRecomendada() {
        return tempRecomendada;
    }
    public void setTempRecomendada(String tempRecomendada) {
        this.tempRecomendada = tempRecomendada;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }
    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public void imprimirDatos(){
        mostrarInfoProducto();
        System.out.println("Codigo organismo Supervision Alimentaria: " + getcodigoSupervAliment());
        System.out.println("Fecha de envasado: " + getFechaEnvasado());
        System.out.println("Temperatura recomendada: " + getTempRecomendada());
        System.out.println("Pais de origen: " + getPaisOrigen());
    }
}