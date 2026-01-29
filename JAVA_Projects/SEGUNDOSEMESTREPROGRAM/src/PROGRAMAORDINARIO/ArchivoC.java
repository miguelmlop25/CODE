package PROGRAMAORDINARIO;

import java.io.File;
import java.io.PrintWriter;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ArchivoC {
    private String nombreArchivo;

    public ArchivoC(String nombreA) {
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

    public void escribirEnArchivo(ArrayList<Computadora> listaComputadoras) {
        try {
            PrintWriter salidaArchivo = new PrintWriter(nombreArchivo);
            for (Computadora librox : listaComputadoras) {
                salidaArchivo.println(librox.formatoArchivo());
            }
            salidaArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Computadora> leerDeArchivo() {
        ArrayList<Computadora> listaLibros = new ArrayList<>();
        try {
            //Abrir el archivo
            File archivoLectura = new File(nombreArchivo);
            Scanner leerArchivo = new Scanner(archivoLectura);
            //Leer el archivo
            while (leerArchivo.hasNext()) {
                String linea = leerArchivo.nextLine();
                String[] valores = linea.split("\\|");//Dividor por |
                int clave = Integer.parseInt(valores[0]);
                String marca = valores[1];
                String modelo = valores[2];
                int nucleos = Integer.parseInt(valores[3]);
                double precio = Double.parseDouble(valores[4]);
                boolean disponible = Boolean.parseBoolean(valores[5]);
                Computadora Librosx = new Computadora(clave, marca, modelo, nucleos, precio, disponible);
                listaLibros.add(Librosx);
            }
            //Cerrar el archivo
            leerArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return listaLibros;
    }
}