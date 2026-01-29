package P05_TAREA.VelocidadDelSonido;

import java.util.Scanner;

public class PruebaVelocidadSonido {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double distancia;

        System.out.println("PROGRAMA PARA CALCULAR LA VELOCIDAD DEL SONIDO");
        System.out.println("1.- Calcular la velocidad del sonido en el Aire");
        System.out.println("2.- Calcular la velocidad del sonido en el Agua");
        System.out.println("3.- Calcular la velocidad del sonido en el Acero");
        System.out.println("-----------------------------------------------");
        System.out.println("Seleccione una opción o digite (4) para salir.");

        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    VelocidadSonido V1 = new VelocidadSonido(distancia);
                    System.out.println("El tiempo que tardara en recorrer el sonido en el AIRE, es: " + V1.calcularVelocidadEnAire());
                    System.out.println("Seleccione una opción");
                    break;
                case 2:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    VelocidadSonido V2 = new VelocidadSonido(distancia);
                    System.out.println("El tiempo que tardara en recorrer el sonido en el AGUA, es: " + V2.calcularVelocidadEnAgua());
                    System.out.println("Seleccione una opción");
                    break;
                case 3:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    VelocidadSonido V3 = new VelocidadSonido(distancia);
                    System.out.println("El tiempo que tardara en recorrer el sonido en el ACERO, es: " + V3.calcularVelocidadEnAcero());
                    System.out.println("Seleccione una opción");
                    break;
                case 4:
                    System.out.println("Saliendo... ");
                    break;
                default:
                    System.out.println("Opción no válida, Escoge entre 1 y 3");
                    break;
            } // fin de switch
        } while (opcion != 4);
    }
}
