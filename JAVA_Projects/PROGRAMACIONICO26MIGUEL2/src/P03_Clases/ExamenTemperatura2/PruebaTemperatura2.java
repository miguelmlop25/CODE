package P03_Clases.ExamenTemperatura2;

import java.util.Scanner;

public class PruebaTemperatura2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Dame los grados en Fahrenheit: ");
        double gradosF = entrada.nextDouble();
        Temperatura2 conversion = new Temperatura2(gradosF);
        System.out.println("Temperatura en Celsius: " + conversion.obtenerCelsius());
        System.out.println("Temperatura en Kelvin: " + conversion.obtenerKelvin());
    }
}
