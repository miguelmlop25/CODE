package P04_Estructuras.AreasTarea;

import java.util.Scanner;

public class PruebaAreaT {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double baseRect;
        double alturaRect;
        double baseTriangRect;
        double alturaTriangRect;
        double radio;
        double perimetro;
        double apotema;

        int opcion;
        System.out.println("PROGRAMA PARA CALCULAR LAS AREAS");
        System.out.println("1.- Area del Rectagulo");
        System.out.println("2.- Area del TrianguloRectangulo");
        System.out.println("3.- Area del Circulo");
        System.out.println("4.- Area del hexagono");
        System.out.println("Elige el area que quieres csalcular");
        opcion = entrada.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Dame la base del rectangulo");
                baseRect = entrada.nextDouble();
                System.out.println("Dame la altura del rectangulo");
                alturaRect = entrada.nextDouble();
                double areaRect;
                areaRect = baseRect * alturaRect;
                System.out.println("El área del rectángulo es: "+ areaRect);
                break;

            case 2:
                System.out.println("Dame la base del triangulo");
                baseTriangRect = entrada.nextDouble();
                System.out.println("Dame la altura del Triangulo");
                alturaTriangRect = entrada.nextDouble();
                double areaTriangRect;
                areaTriangRect = ( baseTriangRect * alturaTriangRect) / 2;
                System.out.println("El área del TrianguloRectángulo es: "+ areaTriangRect);
                break;

            case 3:
                System.out.println("Dame el radio del cículo");
                radio = entrada.nextDouble();
                double areaCirculo;
                areaCirculo = 3.1416 * radio * radio;
                System.out.println("El área del Circulo es: "+ areaCirculo);
                break;
            case 4:
                System.out.println("Dame el perimetro del Hexagono");
                perimetro = entrada.nextDouble();
                System.out.println("Dame la apotema del hexagono");
                apotema = entrada.nextDouble();
                double areaHexagono;
                areaHexagono = (perimetro * apotema) / 2;
                System.out.println("El área del Hexagono es: "+ areaHexagono);
                break;
            default:
                System.out.println("Opción no válida, Escoge entre 1 y 4");
                break;
        }
    }
}
