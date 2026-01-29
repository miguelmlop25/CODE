package P03_Clases.EXamenTemperatura;

import java.util.Scanner;

public class PruebaTemperatura {
    public static void main(String []args){
        Scanner entrada=new Scanner(System.in);
        double ftem;
        System.out.print("Dame la temperatura en Fahrenheit: ");
        ftem = entrada.nextDouble();
        Temperatura T1=new Temperatura(ftem);
        System.out.println("La temperatura en Celsius es: " + T1.obtenerCelsius());
        System.out.println("La temperatura en Kelvin es: " + T1.obtenerKelvin());
    }
}
