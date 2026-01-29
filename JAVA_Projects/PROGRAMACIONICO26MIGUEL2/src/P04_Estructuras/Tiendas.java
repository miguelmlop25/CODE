package P04_Estructuras;

import java.util.Scanner;

/*
* Programa de una tienda.
* Nos pide cuantos productos vamos a pagar
* Nos va pidiendo el precio de cads producto, lo va sumando
* Al final, nos muestra el total de la venta
* 5 productos: 120, 80, 300, 10, 40. Total: $550
* */
public class Tiendas {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double total=0;
        int numeroProductos;
        System.out.println("Tiendita de la esquina");
        System.out.print("Dame el número de productos a comprar: ");
        numeroProductos = entrada.nextInt();
        int contador=1;
        while (contador<= numeroProductos){
            System.out.print("Dame el precio del producto "+ contador+": ");
            double precio= entrada.nextDouble();
            System.out.println("Total antes: "+ total);
            total=total + precio;
            System.out.println("Total después: "+ total);
            contador++;
        }
        System.out.println("Total: "+ total);
    }
}
