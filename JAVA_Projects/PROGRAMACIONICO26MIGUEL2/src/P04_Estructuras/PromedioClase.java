package P04_Estructuras;

import java.util.Scanner;

public class PromedioClase {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        // Para la suma de las calificaciones
        int total=0; // Inicializa el acumulador de las calificaciones
        // Contador para saber cuántas calificaciones se han ingresado
        int contadorCalificaciones=0;  // inicializar el contador

        System.out.print("Escribe la calificación: (-1 para terminar): ");
        int calificacion = entrada.nextInt();
        while (calificacion != -1){
            total = total + calificacion;
            contadorCalificaciones=contadorCalificaciones+1;
            System.out.print("Escriba la calificación (-1 para terminar) : ");
            calificacion = entrada.nextInt();
        }
        System.out.println("Total: " + total);
        System.out.println("Contador: " + contadorCalificaciones);
        //Sacar el promedio solo si contadorCalificaciones != de 0
        if(contadorCalificaciones != 0){
            double promedio = (double)total/contadorCalificaciones;
            System.out.println("Suma Total; " + total);
            System.out.println("Número de calificaciones: " + contadorCalificaciones);
            System.out.printf("El promedio de la clase es %.1f%n", promedio);
        }
        else{
            System.out.println("No se introducjeron calificaciones");
        }
    }
}
