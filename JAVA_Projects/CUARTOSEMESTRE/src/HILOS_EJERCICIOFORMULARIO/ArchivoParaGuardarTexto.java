package HILOS_EJERCICIOFORMULARIO;

import java.io.*;

public class ArchivoParaGuardarTexto {
    private String nombreArchivo;

    public ArchivoParaGuardarTexto(String nombreA) {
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
        ArchivoTextoDiccionario archivoT = new ArchivoTextoDiccionario("textoEscritoHilos.txt");
        archivoT.crearArchivo();
    }
}

