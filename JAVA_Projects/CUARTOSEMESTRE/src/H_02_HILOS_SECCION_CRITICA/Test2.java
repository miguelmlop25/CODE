package H_02_HILOS_SECCION_CRITICA;

public class Test2 {
    public static void main(String[] args) {
        CBuffer Mimuestras = new CBuffer(20);
        CAdquirirDatos adquirirDatos_1 = new CAdquirirDatos(Mimuestras, "hilo-1");
        CAdquirirDatos adquirirDatos_2 = new CAdquirirDatos(Mimuestras, "hilo-2");
        adquirirDatos_1.start();
        adquirirDatos_2.start();
    }
}
