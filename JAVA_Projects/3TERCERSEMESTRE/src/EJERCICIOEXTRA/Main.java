package EJERCICIOEXTRA;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int coordenadaX=0, coordenadaY=0;
        boolean derecha, arriba, izquierda, abajo;
        int numDerecha = 0, numArriba=0, numIzquierda=0, numAbajo=0;


        System.out.println("Desea mover hacia la DERECHA: ");
        derecha = entrada.nextBoolean();
        if(derecha==true){
            System.out.println("¿Cuantos lugares desea mover?: "+ numDerecha);
            Tablero T2 = new Tablero(numDerecha, numArriba, numIzquierda, numAbajo);
            numDerecha = entrada.nextInt();
            System.out.println("LA coordena es:  " + T2.getDerecha());
            //int newCoordenadaX = coordenadaX + 1;
        }
        //
        System.out.println("Desea mover hacia ARRIBA: ");
        arriba = entrada.nextBoolean();
        if(arriba==true){
            Tablero T2 = new Tablero(numDerecha, numArriba, numIzquierda, numAbajo);
            numArriba = entrada.nextInt();
            System.out.println("¿Cuantos lugares desea mover?: "+ numArriba);
            System.out.println("LA coordena es:  " + T2.getArriba());
            //int newCoordenadaX = coordenadaX + 1;
        }
        System.out.println("Desea mover hacia la IZQUIERDA: ");
        izquierda = entrada.nextBoolean();
        if(izquierda==true){
            Tablero T2 = new Tablero(numDerecha, numArriba, numIzquierda, numAbajo);
            numIzquierda = entrada.nextInt();
            System.out.println("¿Cuantos lugares desea mover?: "+ numIzquierda);
            System.out.println("LA coordena es:  " + T2.getIzquierda());
            //int newCoordenadaX = coordenadaX + 1;
        }
        System.out.println("Desea mover hacia ABAJO: ");
        abajo = entrada.nextBoolean();
        if(abajo==true){
            Tablero T2 = new Tablero(numDerecha, numArriba, numIzquierda, numAbajo);
            numAbajo = entrada.nextInt();
            System.out.println("¿Cuantos lugares desea mover?: "+ numAbajo);
            System.out.println("LA coordena es:  " + T2.getAbajo());
            //int newCoordenadaX = coordenadaX + 1;
        }
        Tablero T1 = new Tablero(derecha, arriba, izquierda, abajo);

        ////
        System.out.println("PUNTO INICIAL 0,0");

        if(arriba==true){
            int newCoordenadaY = coordenadaY + 1;
        }

        if(izquierda==true){
            int newCoordenadaX = coordenadaX -1;
        }

        if(abajo==true){
            int newCoordenadaY = coordenadaY - 1;
        }

        System.out.println("COORDENADAS: "+ T1.getCoordenadaX() + " , " + T1.getCoordenadaY());
    }
}
