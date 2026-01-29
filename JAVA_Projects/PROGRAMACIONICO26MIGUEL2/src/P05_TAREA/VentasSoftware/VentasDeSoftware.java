package P05_TAREA.VentasSoftware;

import java.util.Scanner;

public class VentasDeSoftware {
    public static void main(String[] args){
        Scanner entrada=new Scanner (System.in);
        double paquete=99;
        double cantidad;
        double precio;
        double descuento1 = 0;
        double precionuevo;

        System.out.println("ingrese la cantidad");
        cantidad = entrada.nextDouble();
        precio = cantidad * paquete;
        if (cantidad >= 10 && cantidad <= 19){
            descuento1 = 20 * cantidad / 100;
        }
        precionuevo = precio - descuento1;
        System.out.println("El precio del paquete es: " + precionuevo);

    }
}
