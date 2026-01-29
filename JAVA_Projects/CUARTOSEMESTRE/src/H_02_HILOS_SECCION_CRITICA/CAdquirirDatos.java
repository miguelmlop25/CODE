package H_02_HILOS_SECCION_CRITICA;

public class CAdquirirDatos extends Thread{
    private CBuffer muestras; // objeto para almacenar los datos

    public CAdquirirDatos(CBuffer muestrasx, String nombre) // Constructor
    {
        setName(nombre);
        this.muestras=muestrasx;
    }

    public void run(){
        int i = 0;
        do{
            i = muestras.adquirirDato(getName()); // adquirir datos
        } while (muestras.index < muestras.longitud);
    }
}
