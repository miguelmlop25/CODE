package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 15 de agosto de 2021
 * Este programa sirve para calcular el crédito disponible de un cliente
 * */
import java.util.Scanner;

public class CréditoDisponible {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int MaximoCredito;
        double CreditoUtilizado;

        // Pedimos los datos
        System.out.println("¿Cuánto es la cantidad máxima de crédito:");
        MaximoCredito = entrada.nextInt();
        System.out.println("¿Cuánto es el crédito utilizado:");
        CreditoUtilizado = entrada.nextDouble();

        // Calculamos el crédito disponible y lo mostrhamos en pantalla
        double creditoDisponible = MaximoCredito - CreditoUtilizado;
        System.out.println("Tu crédito disponible es de $" +creditoDisponible);

    }
}
