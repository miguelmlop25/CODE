package P01_Fundamentos;
/*
* Programa elaborado por Miguel Moneroy Lopez el 16 de agosto de 2022
* Programa para recibir los datos de un libro y mandarlos a la pantalla
 */
import java.util.Scanner;
public class TiendaLibros {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        String nombre;
        int id;
        double precio;
        char simbolo;
        boolean envioGratuito;
        System.out.println("Proporciona el nombre:");
        nombre= entrada.nextLine();
        System.out.println("Proporciona el id:");
        id= entrada.nextInt();
        System.out.println("Proporciona el precio:");
        precio= entrada.nextDouble();
        System.out.println("Proporciona el simbolo:");
        simbolo= entrada.next().charAt(0);
        System.out.println("Proporciona si es envio gratuito: (true/false)");
        envioGratuito= entrada.nextBoolean();

        System.out.println("\nSalida:");
        System.out.println(nombre + " #" + id);
        System.out.println("Precio" + simbolo + precio);
        System.out.println("Envio gratuito:" + envioGratuito);
    }
}
