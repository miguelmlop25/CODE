package P01_Fundamentos;
/*
* Programa elaborado por Miguel Monroy López. 11 de agosto de 2021
* Este programa sirve para calcular el salario bruto de un empleado
* */
import java.util.Scanner;

public class NominaPago {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int horasTrabajadas;
        double pagoPorHora;

        // Pedimos los datos
        System.out.println("¿Cuántas horas trabajaste:");
        horasTrabajadas = entrada.nextInt();
        System.out.println("¿Cuánto te pagan por hora:");
        pagoPorHora = entrada.nextDouble();

        // Calculamos el pago toal y lo mostrhamos en pantalla
        double pagoTotal = horasTrabajadas * pagoPorHora;
        System.out.println("Tu pago total es de $" +pagoTotal);

    }
}