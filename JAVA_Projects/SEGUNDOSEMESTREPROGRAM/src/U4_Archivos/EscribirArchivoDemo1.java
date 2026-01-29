package U4_Archivos;

import java.io.*;

public class EscribirArchivoDemo1 {
    public static void main(String[] args) throws IOException {
        // Abrir el archivo
        PrintWriter salidaArchivo = new PrintWriter("Nombres.txt");
        // Escribir sobre el archivo
        salidaArchivo.println("Hola mundo");
        salidaArchivo.println("Miguel");
        salidaArchivo.println("Monroy");
        salidaArchivo.println("Lopez");
        // Cerrar el archivo
        salidaArchivo.close();

        System.out.println("Datos grabados en el ardchivo");
    }
}
