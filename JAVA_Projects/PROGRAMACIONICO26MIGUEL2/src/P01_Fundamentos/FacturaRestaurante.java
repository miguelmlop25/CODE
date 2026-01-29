package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 20 de agosto de 2021
 * Programa para calcular el impuesto, la propina y la factura total de la comida de un restaurante
 */
import java.util.Scanner;

public class FacturaRestaurante {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        double cargoPorComida;
        double porcentaje1 = 7.5;
        double porcentaje2 = 18;

        // Pedimos los datos
        System.out.println("¿Cuál es el cargo por comida?:");
        cargoPorComida = entrada.nextInt();

        // Calculamos el monto de impuesto, de la propina y la factura total
        double montoImpuesto = porcentaje1 /100  * cargoPorComida;
        System.out.println("El monto de impuestos es:$" + montoImpuesto);

        double impuestoComida = montoImpuesto + cargoPorComida;

        double montoPropina = porcentaje2 /100 * impuestoComida;
        System.out.println("El monto de la propina es:$" + montoPropina);

        double propinaComida = montoPropina + impuestoComida;

        double facturaTotal = propinaComida;
        System.out.println("La factura total es:$" + facturaTotal);
    }
}
