package P02_Condicionales;

import java.util.Scanner;

/*
* Creado por Miguel Monroy López el 1 de septiembre de 2021
* Este programa pide 3 calificaciones de un alumno y saca el promedio.
* Si el promedio es aprobatorio, muestra las 3 calificaciones, el promedio y
* la leyenda "Aprobó"
* */
public class PromedioAprobatorio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double calificacion1, calificacion2, calificacion3, promedio;
        System.out.println("Saber si un alumno aprobó");
        System.out.print("Dame primera calificación: ");
        calificacion1=entrada.nextDouble();
        System.out.print("Dame segunda calificación: ");
        calificacion2=entrada.nextDouble();
        System.out.print("Dame tercera calificación: ");
        calificacion3=entrada.nextDouble();

        promedio = (calificacion1 + calificacion2 + calificacion3) / 3.0;

        if(promedio >= 6) {
            System.out.println("Tus calificaciones son: "+
                    calificacion1 +", "+ calificacion2 +", "+ calificacion3);
            System.out.printf("Tu promedio es %.1f \n", promedio);
            System.out.println("Estás aprobado.");
        }
        System.out.println("Programa finalizado");
    }

}
