package P03_Clases.ArticuloMinorista;

import java.util.Scanner;

public class PruebaArticuloMinorista {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        String descirpcionA;
        int unidadesDisponiblesA;
        double precioA;
        System.out.println("Articulo n.° 1 ");
        System.out.print("Dame la descripcion del articulo : ");
        descirpcionA = entrada.next();
        System.out.print("Dame las unidades disponibles: ");
        unidadesDisponiblesA = entrada.nextInt();
        System.out.print("Dame el precio : ");
        precioA = entrada.nextDouble();
        ArticuloMinorista ArticuloMinorista1 = new ArticuloMinorista(descirpcionA, unidadesDisponiblesA ,precioA);
        System.out.println("Descripcion\t\tUnidades Disponibles\t\tPrecio");
        System.out.println("------------------------------------------------");
        System.out.println(ArticuloMinorista1.obtenerDatos());

        System.out.println("Articulo n.° 2 ");
        System.out.print("Dame la descripcion del articulo : ");
        descirpcionA = entrada.next();
        System.out.print("Dame las unidades disponibles: ");
        unidadesDisponiblesA = entrada.nextInt();
        System.out.print("Dame el precio : ");
        precioA = entrada.nextDouble();
        ArticuloMinorista ArticuloMinorista2 = new ArticuloMinorista(descirpcionA, unidadesDisponiblesA ,precioA);
        System.out.println("Descripcion\t\tUnidades Disponibles\t\tPrecio");
        System.out.println("------------------------------------------------");
        System.out.println(ArticuloMinorista2.obtenerDatos());

        System.out.println("Articulo n.° 3 ");
        System.out.print("Dame la descripcion del articulo : ");
        descirpcionA = entrada.next();
        System.out.print("Dame las unidades disponibles: ");
        unidadesDisponiblesA = entrada.nextInt();
        System.out.print("Dame el precio : ");
        precioA = entrada.nextDouble();
        ArticuloMinorista ArticuloMinorista3 = new ArticuloMinorista(descirpcionA, unidadesDisponiblesA ,precioA);
        System.out.println("Descripcion\t\tUnidades Disponibles\t\tPrecio");
        System.out.println("------------------------------------------------");
        System.out.println(ArticuloMinorista3.obtenerDatos());
    }
}
