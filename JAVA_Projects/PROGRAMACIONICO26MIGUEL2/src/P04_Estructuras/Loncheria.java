package P04_Estructuras;

import java.util.Scanner;

public class Loncheria {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        // Tortas, Refrescos, Quesadillas, Tacos, Aguas Frescas
        double precioTortas, precioRefrescos, precioQuesadillas, precioTacos,
            precioAguasFrescas;

        // TORTAS $12   De 1 en 1
        System.out.print("Dame el precio de las tortas: ");
        precioTortas=entrada.nextDouble();
        System.out.printf("%15s %8s\n", "Cantidad-tortas", "Total");
        System.out.println("-------------------------------------");
        // for -> Inicio, condición, incremento
        for (int i=1; i<=10; i++){
            System.out.printf("%15d %8.2f\n", i, i * precioTortas);
        }

        // REFRESCOS $15  De 1 en 1
        System.out.print("Dame el precio de los refrescos: ");
        precioRefrescos=entrada.nextDouble();
        System.out.printf("%15s %8s\n", "Cantidad-refrescoss", "Total");
        System.out.println("-------------------------------------");
        for (int i=10; i<=20; i++){
            System.out.printf("%20d %8.2f\n", i, i * precioRefrescos);
        }

        // QUESADILLAS $10  De 4 en 4
        System.out.print("Dame el precio de las quesadillas: ");
        precioQuesadillas=entrada.nextDouble();
        System.out.printf("%20s %8s\n", "Cantidad-quesadillas", "Total");
        System.out.println("-------------------------------------");
        for (int i=12; i<=48; i=i+4){
            System.out.printf("%20d %8.2f\n", i, i * precioQuesadillas);
        }

        // TACOS $12  De 1 en 1, decremento
        System.out.print("Dame el precio de los tacos: ");
        precioTacos=entrada.nextDouble();
        System.out.printf("%20s %8s\n", "Cantidad-tacos", "Total");
        System.out.println("-------------------------------------");
        for (int i=20; i>=10; i--){
            System.out.printf("%20d %8.2f\n", i, i * precioTacos);
        }

        // AGUAS FRESCAS $8  De 10 en 10
        System.out.print("Dame el precio de las Aguas Frescas: ");
        precioAguasFrescas=entrada.nextDouble();
        System.out.printf("%20s %8s\n", "Cantidad-Aguas Frescas", "Total");
        System.out.println("-------------------------------------");
        for (int i=10; i<=100; i=i+10){
            System.out.printf("%22d %8.2f\n", i, i * precioAguasFrescas);
        }
    }
}
