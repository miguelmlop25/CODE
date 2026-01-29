package HILOS_ESTADODORMIDO;

public class PruebaHilosSleep {
    public static void main(String[] args) {
        Thread h1 = new Thread(new Runner());
        h1.start();
    }
}
