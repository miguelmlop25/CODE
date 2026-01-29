package P01_Fundamentos;

import java.util.Scanner;

public class MensajeFelicitacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double calificacion1, calificacion2, calificacion3, promedio;
        System.out.println("Este programa saca el promedio de 3 calificaciones");
        //pedir las 3 calificaciones
        System.out.print("Ingresa la calificación #1: ");
        calificacion1 = entrada.nextDouble();
        System.out.print("Ingresa la calificación #2: ");
        calificacion2 = entrada.nextDouble();
        System.out.print("Ingresa la calificación #3: ");
        calificacion3 = entrada.nextDouble();
        //sacar el promedio
        promedio = (calificacion1 + calificacion2 + calificacion3) / 3;
        System.out.println("El promedio es " + promedio);
        //si el promedio es mayor que 95 mostrar el mensaje "Es un gran promedio"
        if (promedio > 95) {
            System.out.println("Es un gran promedio");
        }
    }
}

