package MUERTESMONTEEVERESTMAPSTREAM;

public class Main {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        ArchivoMonteEverest archivoEverest = new ArchivoMonteEverest("muertes_everest.txt");
        archivoEverest.crearArchivo();
    }
    public static void imprimirLinea() {
        System.out.println();
        System.out.println("----------------------------------------------------------");
    }
}
