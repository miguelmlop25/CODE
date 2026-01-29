package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 20 de agosto de 2021
 * Programa para calcular el porcentaje de hombres y mujeres de una clase
 */
import java.util.Scanner;

public class PorcentajeHombresMujeres {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        double numeroHombres;
        double numeroMujeres;
        double totalEstudiantes;
        double porcentaje = 100;

        // Pedimos los datos
        System.out.println("¿Cuál es el numero de hombres?:");
        numeroHombres = entrada.nextInt();
        System.out.println("¿Cuál es el numero de mujeres?:");
        numeroMujeres = entrada.nextInt();
        System.out.println("¿Cuál es el total de estudiantes?:");
        totalEstudiantes = entrada.nextInt();

        // Calculamos el porcentaje de hombres y de mujeres
        double porcentajeHombres =  numeroHombres / totalEstudiantes * porcentaje;
        System.out.println("El porcentaje de hombres es de:" + porcentajeHombres + "%");

        double porcentajeMujeres =  numeroMujeres / totalEstudiantes * porcentaje;
        System.out.println("El porcentaje de mujeres es de:" + porcentajeMujeres + "%");
    }
}
