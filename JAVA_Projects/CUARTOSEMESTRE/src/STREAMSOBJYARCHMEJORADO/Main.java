package STREAMSOBJYARCHMEJORADO;

public class Main {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        Archivo archivox = new Archivo("books2.txt");
        archivox.crearArchivo();
    }
    public static void imprimirLinea() {
        System.out.println();
        System.out.println("----------------------------------------------------------");
    }
}