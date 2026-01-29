package H_03_USO_DE_STREAMS;

import java.io.*;
public class ArchivoTextoH {
    private String nombreArchivo;

    public ArchivoTextoH(String nombreA) {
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
        ArchivoTextoH archivoH = new ArchivoTextoH("nombres_hombres.txt");
        archivoH.crearArchivo();
    }
}
