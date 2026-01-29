package P09_Programas;

import java.util.Scanner;
public class PruebaVelocidad {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double distancia;
        System.out.println("1 Velocidad en el Aire");
        System.out.println("2 Velocidad en el Agua");
        System.out.println("3 Velocidad en el Acero");
        System.out.println("Seleccione 1, 2, o 3");
        System.out.println("Escribe 4 para salir");
        int opcion;
        do {
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    Velocidad S1 = new Velocidad(distancia);
                    System.out.println("El tiempo es: " + S1.calcularVelocidadEnAire());
                    System.out.println("Seleccione otra opción");
                    break;
                case 2:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    Velocidad S2 = new Velocidad(distancia);
                    System.out.println("El tiempo es: " + S2.calcularVelocidadEnAgua());
                    System.out.println("Seleccione otra opción");
                    break;
                case 3:
                    System.out.println("Ingrese la distancia");
                    distancia = entrada.nextDouble();
                    Velocidad S3 = new Velocidad(distancia);
                    System.out.println("El tiempo es: " + S3.calcularVelocidadEnAcero());
                    System.out.println("Seleccione otra opción");
                    break;
                case 4:
                    System.out.println("Finalizar programa");
                    break;
                default:
                    System.out.println("Selecciona entre 1 y 3");
                    break;
            }
        } while (opcion != 4);
    }
}
