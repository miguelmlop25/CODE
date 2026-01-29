package COLAS;

public class Main {
    public static void main(String[] args) {
        //Creamos 5 jugadores de prueba
        Jugador j1 = new Jugador(1, "José", "Defensa", 3);
        Jugador j2 = new Jugador(2, "Rogelio", "Defensa",  5);
        Jugador j3 = new Jugador(3, "Fernando",  "Medio",  6);
        Jugador j4 = new Jugador(4, "Luis", "Medio",  5);
        Jugador j5 = new Jugador(5, "Mario", "Delantero",  4);

        //Creamos una cola a fila de jugadores
        ColaJugadoresArreglo colaJugadores = new ColaJugadoresArreglo(10);

        //Metemos los 5 jugadores
        colaJugadores.meter(j1);
        colaJugadores.meter(j2);
        colaJugadores.meter(j3);
        colaJugadores.meter(j4);
        colaJugadores.meter(j5);
        System.out.println("---------------------------------------------");
        System.out.println("Los jugadores son: ");
        colaJugadores.imprimirCola();
        System.out.println("---------------------------------------------");
        //quitamos 2 jugadores
        System.out.println("Sacando: "+ colaJugadores.sacar());
        System.out.println("Sacando: "+ colaJugadores.sacar());
        System.out.println("---------------------------------");
        System.out.println("Los jugadores son: ");
        colaJugadores.imprimirCola();
        System.out.println("---------------------------------");
        //Consultamos quien es el primer jugador
        System.out.println();
        System.out.println("Primer jugador: "+ colaJugadores.consultarFrente());
    }
}