package POO.ejem1;

public class PruebaJugador {
    public static void main(String[] args){
        System.out.println("SELECCION MEXICANA");
        Jugador J1=new Jugador();
        J1.setNombre("Guillermo Ochos ");
        J1.setEquipo("Mexico ");
        J1.setPosicion("Portero ");
        J1.setGoles(0);
        System.out.println(J1.obtenerDatos());
        System.out.println("----------------");

        Jugador J2=new Jugador();
        J2.setNombre("Gerardo Arteaga ");
        J2.setEquipo("Mexico ");
        J2.setPosicion("Defensa ");
        J2.setGoles(2);
        System.out.println(J2.obtenerDatos());
        System.out.println("----------------");

        Jugador J3=new Jugador();
        J3.setNombre("Cesar Montes ");
        J3.setEquipo("Mexico ");
        J3.setPosicion("Defensa ");
        J3.setGoles(4);
        System.out.println(J3.obtenerDatos());
        System.out.println("----------------");

        Jugador J4=new Jugador();
        J4.setNombre("Nestor Araujo ");
        J4.setEquipo("Mexico ");
        J4.setPosicion("Defensa ");
        J4.setGoles(1);
        System.out.println(J4.obtenerDatos());
        System.out.println("----------------");

        Jugador J5=new Jugador();
        J5.setNombre("Julio Dominguez ");
        J5.setEquipo("Mexico ");
        J5.setPosicion("Defensa ");
        J5.setGoles(3);
        System.out.println(J5.obtenerDatos());
        System.out.println("----------------");

        Jugador J6=new Jugador();
        J6.setNombre("Hector Herrera ");
        J6.setEquipo("Mexico ");
        J6.setPosicion("Mediocampista ");
        J6.setGoles(2);
        System.out.println(J6.obtenerDatos());
        System.out.println("----------------");

        Jugador J7=new Jugador();
        J7.setNombre("Andres Guardado ");
        J7.setEquipo("Mexico ");
        J7.setPosicion("Mediocampista ");
        J7.setGoles(4);
        System.out.println(J7.obtenerDatos());
        System.out.println("----------------");

        Jugador J8=new Jugador();
        J8.setNombre("Carlos Rodriguez ");
        J8.setEquipo("Mexico ");
        J8.setPosicion("Mediocampista ");
        J8.setGoles(5);
        System.out.println(J8.obtenerDatos());
        System.out.println("----------------");

        Jugador J9=new Jugador();
        J9.setNombre("Hirving Lozano ");
        J9.setEquipo("Mexico ");
        J9.setPosicion("Delantero ");
        J9.setGoles(6);
        System.out.println(J9.obtenerDatos());
        System.out.println("----------------");

        Jugador J10=new Jugador();
        J10.setNombre("Raul Jimenez ");
        J10.setEquipo("Mexico ");
        J10.setPosicion("Delantero ");
        J10.setGoles(3);
        System.out.println(J10.obtenerDatos());
        System.out.println("----------------");

        Jugador J11=new Jugador();
        J11.setNombre("Alexis Vega ");
        J11.setEquipo("Mexico ");
        J11.setPosicion("Delantero ");
        J11.setGoles(2);
        System.out.println(J11.obtenerDatos());
        System.out.println("----------------");

    }
}