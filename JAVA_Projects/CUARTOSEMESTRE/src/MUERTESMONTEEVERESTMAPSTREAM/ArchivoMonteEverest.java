package MUERTESMONTEEVERESTMAPSTREAM;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class ArchivoMonteEverest {
    private String nombreArchivo;
    public ArchivoMonteEverest(String nombreA) {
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
    public void escribirEnArchivo(ArrayList<MonteEverest> ListMonteEverest) {
        try {
            PrintWriter salidaArchivo = new PrintWriter(nombreArchivo);
            for (MonteEverest monteEverestAux : ListMonteEverest) {
                salidaArchivo.println(monteEverestAux.formatoArchivo());
            }
            salidaArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    } // fin de escribirEnArchivo
    public ArrayList<MonteEverest> leerDeArchivo() {
        ArrayList<MonteEverest> ListMonteEverest = new ArrayList<>();
        try {
            // Abrir el archivo
            File archivoLectura = new File(nombreArchivo);
            Scanner leerArchivo = new Scanner(archivoLectura);
            // Leer el archivo
            while (leerArchivo.hasNext()) {
                String linea = leerArchivo.nextLine();
                String[] valores = linea.split("\\|"); //Dividir por |

                String nombre = valores[0];
                String fecha = valores[1];
                double edad = Double.parseDouble(valores[2]);
                String expedicion = valores[3];
                String nacionalidad = valores[4];
                String causaMuerte = valores[5];
                String ubicacion = valores[6];

                MonteEverest monteEverestAux = new MonteEverest(nombre, fecha, edad, expedicion, nacionalidad, causaMuerte, ubicacion);
                ListMonteEverest.add(monteEverestAux);
            }
            // Cerrar el archivo
            leerArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return ListMonteEverest;
    } // fin de leerDeArchivo
}