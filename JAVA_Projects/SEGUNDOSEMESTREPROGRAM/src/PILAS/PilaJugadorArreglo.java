package PILAS;

import java.util.EmptyStackException;

public class PilaJugadorArreglo {
    private Jugador[] pila;
    private int top;

    public PilaJugadorArreglo(int capacidad){
        pila = new Jugador[capacidad];
    }

    public void push(Jugador eljugador){
        if(top == pila.length){
            // es necesario redimensionar el arreglo
            Jugador[] newArray=new Jugador[2 * pila.length];
            System.arraycopy(pila, 0, newArray, 0, pila.length);
            pila = newArray;
        }

        pila[top++]= eljugador;
    }

    public Jugador pop(){
        if(estaVacia()) {
            throw new EmptyStackException();
        }
        Jugador eljugador = pila[--top];
        pila[top] = null;
        return eljugador;
    }

    public Jugador consultartop(){
        if (estaVacia()) {
            throw new EmptyStackException();
        }
        return pila[top -1];
    }

    public int numElememtos(){
        return top;
    }

    public boolean estaVacia(){
        return top == 0;
    }

    public void imprimirPila(){
        for (int i=top-1; i>=0; i--){
            System.out.println(pila[i]);
        }
    }

}