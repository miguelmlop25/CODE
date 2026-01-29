package MAPACONTEOPALABRAS;

import java.io.*;
public class ArchivoTexto {
    private String nombreArchivo;

    public ArchivoTexto(String nombreA) {
        this.nombreArchivo = nombreA;
    }

    public void crearArchivo() {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            try {
                PrintWriter salidaArchivo = new PrintWriter(nombreArchivo);
                System.out.println("El archivo " + nombreArchivo + " se ha creado.");
                salidaArchivo.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        ArchivoTexto archivoT = new ArchivoTexto("melville-moby_dick.txt");
        archivoT.crearArchivo();
    }
}

