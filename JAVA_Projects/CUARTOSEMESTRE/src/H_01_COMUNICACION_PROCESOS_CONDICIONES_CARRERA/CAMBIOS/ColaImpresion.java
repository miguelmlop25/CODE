package H_01_COMUNICACION_PROCESOS_CONDICIONES_CARRERA.CAMBIOS;

public class ColaImpresion extends Thread {
    int siguiente_ranura_libre;
    String nombreArchivo;
    @Override
    public void run() {
        colocarArchivos();
    }
    public synchronized void colocarArchivos() {
        // Código de la región critica
        /*
        * 1 lee entrada (lee del archivo)
        2 siguiente_ranura_libre = entrada
        3 spooler[siguiente_ranura_libre] = nombreArchivo
        4 entrada = siguiente_ranura_libre + 1 (escribe en el archivo)
        * */
        VariablesCompartidas.entrada = Archivo.leeEntrada();
        siguiente_ranura_libre = VariablesCompartidas.entrada;
        System.out.println("Ranura libre: " + siguiente_ranura_libre);
        nombreArchivo = Thread.currentThread().getName() +
                siguiente_ranura_libre + ".txt";
        VariablesCompartidas.spooler[siguiente_ranura_libre] = nombreArchivo;
        System.out.println(nombreArchivo);
        VariablesCompartidas.entrada = siguiente_ranura_libre + 1;
        Archivo.escribeEntrada("" + VariablesCompartidas.entrada);
        System.out.println("Siguiente ranura libre: " + VariablesCompartidas.entrada);
        System.out.println("--------------------------------------------");
    }
}
