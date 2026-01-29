package H_01_COMUNICACION_PROCESOS_CONDICIONES_CARRERA;

public class PruebaColaImpresion {
    public static void main(String[] args) {
        Archivo.escribeEntrada("7");
        ColaImpresion colaImpresionX = new ColaImpresion();
        Thread procesoA = new Thread(colaImpresionX);
        procesoA.setName("A");
        Thread procesoB = new Thread(colaImpresionX);
        procesoB.setName("B");
        //Solo se arranca el hilo A
        procesoA.start();
        procesoB.start();//////////////////
        // Hacer que el programa principal pueda continuar hasta
        // que se hayan ejecutado sus hilos hijo
        do {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Hilo principal interrumpido");
            }
        } while (procesoA.isAlive() || procesoB.isAlive());
        // Se imprime el contenido de los primeros elementos de la cola de impresión
        System.out.println("----------------------------");
        for (int i = 0; i < 10; i++) {
            System.out.println(i + ": " + VariablesCompartidas.spooler[i]);
        }
    }
}