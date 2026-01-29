package P09_Programas;

import java.util.Scanner;

public class Calorias {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int galletasC;
        int calorias=3000;
        int galletas=40;
        System.out.print("Ingresa el numero de galletas consumidas:");
        galletasC=entrada.nextInt();
        double caloriasConsumidas = galletasC * calorias / galletas;
        System.out.println("El numero de calorias consumidas es:"+ caloriasConsumidas);
    }
}