package VENTASVIDEOJUEGOS;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class ArchivoVideojuego {
    private String nombreArchivo;
    public ArchivoVideojuego(String nombreA) {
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
    public void escribirEnArchivo(ArrayList<Videojuego> ListVideojuegos) {
        try {
            PrintWriter salidaArchivo = new PrintWriter(nombreArchivo);
            for (Videojuego videojuegoAux : ListVideojuegos) {
                salidaArchivo.println(videojuegoAux.formatoArchivo());
            }
            salidaArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    } // fin de escribirEnArchivo
    public ArrayList<Videojuego> leerDeArchivo() {
        ArrayList<Videojuego> ListVideojuegos = new ArrayList<>();
        try {
            // Abrir el archivo
            File archivoLectura = new File(nombreArchivo);
            Scanner leerArchivo = new Scanner(archivoLectura);
            // Leer el archivo
            while (leerArchivo.hasNext()) {
                String linea = leerArchivo.nextLine();
                String[] valores = linea.split("\\|"); //Dividir por |

                int indice = Integer.parseInt(valores[0]);
                String titulo = valores[1];
                String plataforma = valores[2];
                int anio = Integer.parseInt(valores[3]);
                String genero = valores[4];
                String publisher = valores[5];
                float ventas_NA = Float.parseFloat(valores[6]);
                float ventas_EU = Float.parseFloat(valores[7]);
                float ventas_JP = Float.parseFloat(valores[8]);
                float ventas_Globales = Float.parseFloat(valores[9]);

                Videojuego videojuegoAux = new Videojuego(indice, titulo, plataforma, anio, genero, publisher, ventas_NA, ventas_EU, ventas_JP, ventas_Globales);
                ListVideojuegos.add(videojuegoAux);
            }
            // Cerrar el archivo
            leerArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return ListVideojuegos;
    } // fin de leerDeArchivo
}