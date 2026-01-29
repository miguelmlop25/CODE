package EJERCICIOEXTRA;

public class Tablero {
    private int coordenadaX=0;
    private int coordenadaY=0;
    private boolean derecha, arriba, izquierda, abajo;
    private int numDerecha, numArriba, numIzquierda, numAbajo;

    public Tablero(int coordenadaX, int coordenadaY){
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
    }

    public Tablero(boolean derecha, boolean arriba, boolean izquierda, boolean abajo) {
        this.derecha = derecha;
        this.arriba = arriba;
        this.izquierda = izquierda;
        this.abajo = abajo;
    }

    public Tablero(int numDerecha, int numArriba, int numIzquierda, int numAbajo){
        this.numDerecha = numDerecha;
        this.numArriba = numArriba;
        this.numIzquierda = numIzquierda;
        this.numAbajo = numAbajo;
    }
    //
    public int getCoordenadaX() {
        return coordenadaX;
    }
    public int getCoordenadaY(){
        return coordenadaY;
    }
    //
    public int getNumDerecha() {
        return numDerecha;
    }

    public int getNumArriba() {
        return numArriba;
    }

    public int getNumIzquierda() {
        return numIzquierda;
    }

    public int getNumAbajo() {
        return numAbajo;
    }
    //

    public boolean isDerecha() {
        return derecha;
    }

    public boolean isArriba() {
        return arriba;
    }

    public boolean isIzquierda() {
        return izquierda;
    }

    public boolean isAbajo() {
        return abajo;
    }
    /////
    public int getDerecha() {
        int newDerecha = coordenadaX + numDerecha;
        return newDerecha;
    }

    public int getArriba() {
        int newArriba = coordenadaY + numArriba;
        return newArriba;
    }

    public float getAbajo(){
        float abajo = coordenadaY - numAbajo ;
        return abajo;
    }

    public float getIzquierda(){
        float izquierda = coordenadaX - numIzquierda ;
        return izquierda;
    }
    ////

}
