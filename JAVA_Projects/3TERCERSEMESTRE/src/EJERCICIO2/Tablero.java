package EJERCICIO2;

public class Tablero {

    private float CoordenadaX=0;
    private float CoordenadaY=0;

    private float movArriba=0;
    private float movAbajo=0;
    private float movIzquierda=0;
    private float movDerecha=0;

    public Tablero(float movArriba, float movAbajo, float movIzquierda, float movDerecha){
        this.movArriba = movArriba;
        this.movAbajo = movAbajo;
        this.movIzquierda = movIzquierda;
        this.movDerecha = movDerecha;
    }

    public float getAvanzarArrib(){
        float avanzarArrib = movArriba + CoordenadaY;
        return avanzarArrib;
    }

    public float getAvanzarAbj(){
        float avanzarAbj = movAbajo - CoordenadaY;
        return avanzarAbj;
    }

    public float getAvanzarIzq(){
        float avanzarIzq = movIzquierda - CoordenadaX;
        return avanzarIzq;
    }

    public float getAvanzarDer(){
        float avanzarDer = movDerecha + CoordenadaX;
        return avanzarDer;
    }

    public float getCoordenadaX() {
        return CoordenadaX;
    }
    public float getCoordenadaY() {
        return CoordenadaY;
    }
}
