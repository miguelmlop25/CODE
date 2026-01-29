package P01_Fundamentos;
/*
 * Programa elaborado por Miguel Monroy López. 20 de agosto de 2021
 * Este programa sirve para calcular el numero total de calorias consumidas
*/
import java.util.Scanner;

public class CaloriasGalletas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // Para la entrada de datos
        // Declarar las variables
        int numeroGalletasConsumidas;
        int totalDeCalorias = 3000;
        int totalDeGalletas = 40;

        // Pedimos los datos
        System.out.println("¿Cuantas galletas consumiste?:");
        numeroGalletasConsumidas = entrada.nextInt();


        // Calculamos la cantidad de calorias consumidas y lo mostramos en pantalla
        double caloriasConsumidas = numeroGalletasConsumidas * totalDeCalorias / totalDeGalletas;
        System.out.println("El número total de calorías consumidas es de:" + caloriasConsumidas);

    }
}
