package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 15 de agosto de 2021
 * Este programa sirve para calcular el saldo actual en una cuenta de ahorros
 * */
import java.util.Scanner;

public class SaldoDeLaCuenta {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int saldoInicial;
        double montoDepositos;
        double montoRetiros;

        // Pedimos los datos
        System.out.println("¿Cuanto es el saldo inicial de la cuenta?:");
        saldoInicial = entrada.nextInt();
        System.out.println("¿Cual es el monto total en dolares de depositos?:");
        montoDepositos = entrada.nextDouble();
        System.out.println("Cuanto es el monto total en dolares de retiros:");
        montoRetiros = entrada.nextInt();

        // Calculamos el saldo actual y lo mostrhamos en pantalla
        double saldoActual = saldoInicial + montoDepositos - montoRetiros;
        System.out.println("El saldo actual de la cuenta de ahorro es de $" +saldoActual);

    }
}
