package P05_TAREA.Simulacion;

import P04_Estructuras.EjercicioDados.Dado;
import java.util.Scanner;

public class JuegoPesca {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("JUEGO DE PESCA");
        System.out.println("Escribe 1 para pescar ó 2 para salir");

        int contador=0;
        int puntos1=0, puntos2=0, puntos3=0, puntos4=0, puntos5=0, puntos6=0;
        int puntajeTotal=0;

        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    Dado dado1 = new Dado(6);
                    dado1.lanzar();
                    System.out.println("Dado cayó en: " + dado1.dobtenerValor());
                    contador++;

                    if(dado1.dobtenerValor()==1){
                        System.out.println("Ganaste: un pez mediano");
                        puntos1=7;
                    }
                    if(dado1.dobtenerValor()==2){
                        System.out.println("No ganaste nada");
                        puntos2=1;
                    }
                    if(dado1.dobtenerValor()==3){
                        System.out.println("Ganaste: un zapato ");
                        puntos3=2;
                    }
                    if(dado1.dobtenerValor()==4){
                        System.out.println("Ganaste: un pecesito");
                        puntos4=5;
                    }
                    if(dado1.dobtenerValor()==5){
                        System.out.println("Ganaste: un zapato viejo");
                        puntos5=3;
                    }
                    if(dado1.dobtenerValor()==6){
                        System.out.println("Ganaste: un pez enorme");
                        puntos6=10;
                    }
                    puntajeTotal = puntos1 + puntos2 + puntos3 + puntos4 + puntos5 + puntos6;
                    System.out.println("Quiere seguir pescando? Escribe 1 para confirmar");
                    break;
                case 2:
                    System.out.println("Saliendo... ");
                    break;
                default:
                    System.out.println("Opción no válida, Escoge entre 1 y 2");
                    break;
            }
        }while (opcion != 2);
        System.out.println("Rondas de juego: " + contador);
        System.out.println("Felicidades, tu puntaje fue de: "+ puntajeTotal);
    }
}

