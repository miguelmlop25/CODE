package P06_Arreglos;

import java.util.Scanner;

public class ArreglosV {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] voltios = new double[9];
        System.out.println("Guardando los datos en el arreglo");
        for(int i=0; i<9; i++){
            System.out.print((i+1)+ ". Digite el número de voltios: ");
            voltios[i]= entrada.nextDouble();
        }
        System.out.println("Imprimir los elementos del arreglo");
        for (double i:voltios){
            System.out.println("Número de voltios: "+i);
        }
    }
}
