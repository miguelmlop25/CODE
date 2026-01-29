package P03_Clases.EjercicioMascota;

import java.util.Scanner;

public class MascotaCPrueba {
    public static void main(String[] args){
        Scanner entrada=new Scanner(System.in);
        String nombrex, animalx;
        int edadx;
        System.out.print("Dame el nombre de la primera mascota: ");
        nombrex = entrada.next();
        System.out.print("Dame el tipo de animal (perro, gato, pájaro): ");
        animalx = entrada.next();
        System.out.print("Dame la edad del animal en años: ");
        edadx = entrada.nextInt();
        MascotaC miMascota1= new MascotaC(nombrex, animalx ,edadx);
        System.out.println("Nombre\t\tAnimal\t\tEdad");
        System.out.println("------------------------------------------------");
        System.out.println(miMascota1.obtenerDatos());

        //segunda mascota
        System.out.print("Dame el nombre de la segunda mascota: ");
        nombrex = entrada.next();
        System.out.print("Dame el tipo de animal (perro, gato, pájaro): ");
        animalx = entrada.next();
        System.out.print("Dame la edad del animal en años: ");
        edadx = entrada.nextInt();
        MascotaC miMascota2= new MascotaC(nombrex, animalx ,edadx);
        System.out.println("Nombre\t\tAnimal\t\tEdad");
        System.out.println("------------------------------------------------");
        System.out.println(miMascota2.obtenerDatos());

        //tercera mascota
        System.out.print("Dame el nombre de la tercera mascota: ");
        nombrex = entrada.next();
        System.out.print("Dame el tipo de animal (perro, gato, pájaro):");
        animalx = entrada.next();
        System.out.print("Dame la edad del animal en años: ");
        edadx = entrada.nextInt();
        MascotaC miMascota3= new MascotaC(nombrex, animalx ,edadx);
        System.out.println("Nombre\t\tAnimal\t\tEdad");
        System.out.println("------------------------------------------------");
        System.out.println(miMascota3.obtenerDatos());
    }
}
