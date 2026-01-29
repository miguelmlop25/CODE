package TAREASTREAMS;

public class Main {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        ArchivoEmpleados archivox = new ArchivoEmpleados("empleados.txt");
        archivox.crearArchivo();
    }
    public static void imprimirLinea() {
        System.out.println();
        System.out.println("----------------------------------------------------------");
    }
}