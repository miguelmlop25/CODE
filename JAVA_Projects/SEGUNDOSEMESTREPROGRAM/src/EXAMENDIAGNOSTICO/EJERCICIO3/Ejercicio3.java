package EXAMENDIAGNOSTICO.EJERCICIO3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] calificaciones = new double[5];
        double sumacalif = 0, promedio;

        System.out.println("CALIFICACIONES");
        for (int i = 0; i < 5; i++) {
            System.out.print((i + 1) + ". Escribe la calificacion: ");
            calificaciones[i] = entrada.nextDouble();
            sumacalif += calificaciones[i];
        }
        System.out.println();
        System.out.println("Las calificaciones son: ");
        for (int i = 0; i < 5; i++) {
            System.out.println(calificaciones[i]);
        }
        System.out.println();
        promedio = sumacalif / 5;
        System.out.println("El promedio del alumno es: " + promedio);

        double mayor;
        double menor;
        mayor = menor = calificaciones[0];
        for (int i=0; i<5; i++){
            if (calificaciones[i] > mayor){
                mayor = calificaciones[i];
            }
            else if (calificaciones[i] < menor){
                menor = calificaciones[i];
            }
        }
        System.out.println("La calificacion mas alta es: "+ mayor);
        System.out.println("La calificacion mas baja es: "+ menor);
    }
}