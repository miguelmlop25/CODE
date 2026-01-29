package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 20 de agosto de 2021
 * Programa para calcular la cantidad de personas que consumen bebidas energéticas, y las que prefieren las de sabor con cítricos
 */
import java.util.Scanner;

public class BebidasEnergeticas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int porcentaje1 = 18;
        int porcentaje2 = 58;
        int clientes = 15000;
        int cien = 100;

        // Calculamos la cantidad de clientes que compran y lo mostramos en pantalla
        int cantidadClientes = porcentaje1 * clientes / cien;
        System.out.println("¿Cuál es la cantidad de clientes que compran bebidas energéticas?:" + cantidadClientes);

        int cantidadClientesCitricos = cantidadClientes * porcentaje2 / cien;
         System.out.println("¿De esos clientes cuántos prefieren bebidas con sabores cítricos?:" + cantidadClientesCitricos);
         }
}