package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 20 de agosto de 2021
 * Programa para calcular la cantidad de ingredientes necesarios para hacer galletas
 */
import java.util.Scanner;

public class IngredientesGalletas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        double numeroGalletas;
        double azucar = 1.5;
        double mantequilla = 1;
        double harina = 2.75;
        double galletasTotal = 48;

        // Pedimos los datos
        System.out.println("¿Cuantas galletas quiere hacer?:");
        numeroGalletas = entrada.nextInt();


        // Calculamos la cantidad de tazas requeridas de cada ingrediente
        double cantidadTazas1 = numeroGalletas * azucar / galletasTotal;
        System.out.println("La cantidad requerida de tazas de azúcar es de:" + cantidadTazas1);

        double cantidadTazas2 = numeroGalletas * mantequilla / galletasTotal;
        System.out.println("La cantidad requerida de tazas de mantequilla es de:" + cantidadTazas2);

        double cantidadTazas3 = numeroGalletas * harina / galletasTotal;
        System.out.println("La cantidad requerida de tazas de harina es de:" + cantidadTazas3);

    }
}