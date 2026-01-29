package HILOS_EJERCICIOFORMULARIO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CargarArchivoEnArrayList {
    public static ArrayList<String> cargarArchivo(String nombreArchivo) {
        ArrayList<String> lineasArchivo = new ArrayList<>();
        try {
            BufferedReader lectorArchivo = new BufferedReader(new FileReader(nombreArchivo));
            String linea;
            while ((linea = lectorArchivo.readLine()) != null) {
                lineasArchivo.add(linea);
            }
            lectorArchivo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lineasArchivo;
    }

    public static void main(String[] args) {
        ArrayList<String> diccionario = cargarArchivo("dict.txt");
        System.out.println(diccionario);
    }
}
