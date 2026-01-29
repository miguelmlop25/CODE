package H_03_USO_DE_STREAMS;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamsPersonas {
    public static void main(String[] args) {
        // Leer el contenido de los dos archivos en arreglos separados
        String[] nombresMujeres = leerArchivo("nombres_mujeres.txt");
        String[] nombresHombres = leerArchivo("nombres_hombres.txt");

        // Usando Streams convierte a mayúsculas todos los nombres del arreglo de mujeres
        System.out.println("Nombres de mujeres en mayúsculas:");
        String[] nombresMujeresMayusculas = Arrays.stream(nombresMujeres)
                .map(String::toUpperCase)
                .toArray(String[]::new);
        Arrays.stream(nombresMujeresMayusculas).forEach(System.out::println);

        // El usuario elige ingresar el nombre de un niño o de una niña, y realiza una búsqueda para saber si es popular o no
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nElige el tipo de nombre (niño/niña) para consultar: ");
        String tipoNombre = scanner.nextLine();
        Predicate<String> nombreP;
        if (tipoNombre.equalsIgnoreCase("niña")) {
            nombreP = nombre -> Arrays.stream(nombresMujeres).anyMatch(nombre::equalsIgnoreCase);
        } else if (tipoNombre.equalsIgnoreCase("niño")) {
            nombreP = nombre -> Arrays.stream(nombresHombres).anyMatch(nombre::equalsIgnoreCase);
        } else {
            System.out.println("Opción no válida, elige otra opción");
            return;
        }
        System.out.print("Ingresa un nombre para buscar: ");
        String nombreIngresado = scanner.nextLine();
        boolean popular = nombreP.test(nombreIngresado);
        if (popular) {
            System.out.println("El nombre ingresado SI se encuentra entre los más populares");
        } else {
            System.out.println("El nombre ingresado NO se encuentra entre los más populares");
        }

        // Combinar los arreglos de mujeres y de hombres, usando Streams mostrar los nombres que empiecen con la letra A
        System.out.println("\nNombres de mujeres y hombres, que empiezan con la letra A:");
        Stream.concat(Arrays.stream(nombresMujeres), Arrays.stream(nombresHombres))
                .filter(nombre -> nombre.startsWith("A"))
                .forEach(System.out::println);
    }
    private static String[] leerArchivo(String nombreArchivo) {
        try {
            Path archivo = Path.of(nombreArchivo);
            return Files.lines(archivo).toArray(String[]::new);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + nombreArchivo);
            e.printStackTrace();
            return new String[0];
        }
    }
}
