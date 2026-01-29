package TAREA_EXTRA;

import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;

public class ArchivoCadenas {
    protected Scanner entradaArchivo;
    protected PrintWriter salidaArchivo;
    protected String nombreArchivo = "";
    protected ArrayList<String> listaRegistros;

    //Constructor
    public ArchivoCadenas(String nombreArchivoEntrada){
        this.nombreArchivo = nombreArchivoEntrada;
        // Asegurarse de crear el archivo si no existe.
        crearArchivo();
        listaRegistros = new ArrayList<>();
    }

    protected void escribir () {
        for (String registro : listaRegistros) {
            salidaArchivo.format("%s\n", registro);

        }
    }

    protected void leer () {
        while (entradaArchivo.hasNext()) {
            String linea = entradaArchivo.nextLine();
            listaRegistros.add(linea);
        }
    }

    public void EscribirEnArchivo (ArrayList < String > lista) {
        listaRegistros = lista;

        try {
            salidaArchivo = new PrintWriter(nombreArchivo);
        } catch (FileNotFoundException fileEx) {
            System.err.println("Error al crear el archivo.");
            System.exit(1);
        }

        try {
            escribir();
            salidaArchivo.flush();
        } catch (Exception ex) {
            ex.printStackTrace();
            System.exit(1);
        }
        if (salidaArchivo != null) {
            salidaArchivo.close();
        }
    }//


    public ArrayList<String> LeerArchivo () {
        try {
            File archivo = new File(nombreArchivo);
            entradaArchivo = new Scanner(archivo);
        } catch (FileNotFoundException fileEx) {
            System.err.println("Error al abrir el archivo.");
            System.exit(1);
        }
        try {
            leer();
        } catch (Exception ex) {
            ex.printStackTrace();
            System.exit(1);
        }

        if (entradaArchivo != null) {
            entradaArchivo.close();
        }
        return listaRegistros;
    }
    private void crearArchivo() {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            try {
                PrintWriter nuevoArchivo = new PrintWriter(nombreArchivo);
                nuevoArchivo.close();
            } catch (FileNotFoundException fileEx) {
                System.out.println("Error al crear el archivo.");
                System.exit(1);
            }
        }
    }
}


