package H_02_HILOS_SECCION_CRITICA;

public class Test {
    public static void main(String[] args) {
        CBuffer Mimuestras = new CBuffer(20);
        CAdquirirDatos adquirirDatos_1 = new CAdquirirDatos(Mimuestras, "hilo-1");
        adquirirDatos_1.start();
    }
}
