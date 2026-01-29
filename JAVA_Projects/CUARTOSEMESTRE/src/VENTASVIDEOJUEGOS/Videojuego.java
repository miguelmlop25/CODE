package VENTASVIDEOJUEGOS;

public class Videojuego {
    private int indice;
    private String titulo;
    private String plataforma;
    private int anio;
    private String genero;
    private String publisher;
    private float ventas_NA;
    private float ventas_EU;
    private float ventas_JP;
    private float ventas_Globales;

    public Videojuego(int indice, String titulo, String plataforma, int anio, String genero, String publisher, float ventas_NA, float ventas_EU, float ventas_JP, float ventas_Globales) {
        this.indice = indice;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.anio = anio;
        this.genero = genero;
        this.publisher = publisher;
        this.ventas_NA = ventas_NA;
        this.ventas_EU = ventas_EU;
        this.ventas_JP = ventas_JP;
        this.ventas_Globales = ventas_Globales;
    }

    public int getIndice() {
        return indice;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public int getAnio() {
        return anio;
    }

    public String getGenero() {
        return genero;
    }

    public String getPublisher() {
        return publisher;
    }

    public float getVentas_NA() {
        return ventas_NA;
    }

    public float getVentas_EU() {
        return ventas_EU;
    }

    public float getVentas_JP() {
        return ventas_JP;
    }

    public float getVentas_Globales() {
        return ventas_Globales;
    }

    @Override
    public String toString(){
        return String.format("%-12s %-12s %12s %12s %12s %12s %12s %12s %12s %12s",
              indice, titulo, plataforma, anio, genero, publisher, ventas_NA, ventas_EU, ventas_JP, ventas_Globales);
    }


    public String formatoArchivo() {
        return indice + "|" + titulo + "|" + plataforma + "|" + anio  + "|" + genero + "|" + publisher + "|" + ventas_NA + "|" + ventas_EU + "|" + ventas_JP + "|" + ventas_Globales;
    }
}
