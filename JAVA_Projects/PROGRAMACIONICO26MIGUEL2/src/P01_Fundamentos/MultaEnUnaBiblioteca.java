package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 15 de agosto de 2021
 * Este programa sirve para calcular el monto total de una multa pagada a la biblioteca
 * */
import java.util.Scanner;

public class MultaEnUnaBiblioteca {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int cantidadDeDias;
        double multaPorDia;

        // Pedimos los datos
        System.out.println("Cantidad de dias posteriores a la fecha de devolucion del libro:");
        cantidadDeDias = entrada.nextInt();
        System.out.println("Cobro de multa por dia:");
        multaPorDia = entrada.nextDouble();

        // Calculamos la multa total a pagar y lo mostrhamos en pantalla
        double montoTotalDeMulta = cantidadDeDias * multaPorDia;
        System.out.println("La multa total pagada a la biblioteca es de $" +montoTotalDeMulta);

    }
}
