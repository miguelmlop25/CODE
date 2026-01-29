package P05_TAREA.Poblacion;

import java.util.Scanner;

public class PruebaPoblacion {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int numeroInicialOrg;
        int aumentoPorcentajeDiario;
        int numeroDeDias;

        System.out.println("Programa para predecir el aumento de una población de organismos");
        System.out.println("Ingrese el numero inicial de organismos");
        numeroInicialOrg = entrada.nextInt();
        if (numeroInicialOrg < 2) {
            System.out.println("No puede ingresar un numero menor a 2");
            numeroInicialOrg = entrada.nextInt();
        }
        System.out.println("Ingrese el % de aumento diario promedio");
        aumentoPorcentajeDiario = entrada.nextInt();
        if (aumentoPorcentajeDiario <= -1){
            System.out.println("No puede ingresar un numero negativo");
            aumentoPorcentajeDiario = entrada.nextInt();
        }
        System.out.println("Ingrese el numero de dias que se multiplicaran");
        numeroDeDias = entrada.nextInt();
        if (numeroDeDias < 1) {
            System.out.println("No puede ingresar un número menor que 1");
            numeroDeDias = entrada.nextInt();
        }
        Población P1 = new Población(numeroInicialOrg, aumentoPorcentajeDiario, numeroDeDias);
        P1.obtenerPoblacionTotal();

        System.out.println("DIA\t\t\t\tPOBLACIÓN");
        System.out.println("1\t\t\t\t"+numeroInicialOrg);
        System.out.println("2\t\t\t\t"+ P1.obtenerPoblacionTotal());
        for (int i=3; i<=numeroDeDias; i++){
            System.out.println(i);
        }
    }
}
