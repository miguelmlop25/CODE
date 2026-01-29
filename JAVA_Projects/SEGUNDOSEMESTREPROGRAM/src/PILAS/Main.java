package PILAS;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        int opcion;
        Scanner entrada = new Scanner(System.in);

        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Menú de operaciones");
        System.out.println("1. Meter jugador");
        System.out.println("2. Sacar jugador");
        System.out.println("3. Imprimir pila jugadores");//
        System.out.println("4. Consultar top de pila");
        System.out.println("5. Salir");
        System.out.println("Elige una opción: ");

        PilaJugadorArreglo pilaE = new PilaJugadorArreglo(10);
        Jugador j1 = new Jugador(1, "José", "Defensa", 3);
        Jugador j2 = new Jugador(2, "Rogelio", "Defensa", 5);
        Jugador j3 = new Jugador(3, "Fernando", "Medio", 6);
        Jugador j4 = new Jugador(4, "Luis", "Medio", 5);
        Jugador j5 = new Jugador(5, "Mario", "Delantero", 4);

        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingresando elementos");
                    pilaE.push(j1);
                    pilaE.push(j2);
                    pilaE.push(j3);
                    pilaE.push(j4);
                    pilaE.push(j5);
                    pilaE.imprimirPila();
                    break;
                case 2:
                    System.out.println("Sacando: " + pilaE.pop());
                    break;
                case 3:
                    pilaE.imprimirPila();
                    break;
                case 4:
                    System.out.println("Elemento top: " + pilaE.consultartop());
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida, escoje otra opción");
                    break;
            }
        }while (opcion !=5);
    }
}


