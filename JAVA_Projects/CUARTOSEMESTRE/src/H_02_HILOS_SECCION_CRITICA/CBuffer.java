package H_02_HILOS_SECCION_CRITICA;

public class CBuffer {
    // Atributos
    private double[] muestras;
    public int index = 0;
    public int longitud;

    // Métodos
    public CBuffer(int n){
        if (n < 1) n = 10;
        longitud = n;
        muestras = new double[n];
    }

    public double obtener (int i){
        return muestras[i];
    }

    public void asignar(double x, int i){
        muestras[i]=x;
    }

    // Sincronizacion de hilos. Trabajar con secciones críticas
    //public int adquirirDato(String hilo){
      //  if (index >= longitud) return longitud;
      //  double x = Math.round(Math.random() * 10) + 1;
      //  System.out.println(hilo + " tomó la muestra " + index + ", valor:" + x);
      //  asignar(x, index);
      //  System.out.println("valor [" + index + "]: " + obtener(index));
      //  index++;
      //  return index;
    //}

    // Codigo requerido para evitar la sección crítica y sincronizar los hilos
    public synchronized int adquirirDato(String hilo){
        if (index >= longitud) return longitud;
        double x = Math.round(Math.random() * 10) + 1;
        System.out.println(hilo + " tomó la muestra " + index + ", valor:" + x);
        asignar(x, index);
        System.out.println("valor [" + index + "]: " + obtener(index));
        index++;
        return index;
    }

}
