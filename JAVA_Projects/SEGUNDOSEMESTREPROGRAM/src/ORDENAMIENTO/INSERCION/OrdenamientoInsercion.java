package ORDENAMIENTO.INSERCION;

public class OrdenamientoInsercion {
    private int[] x;
    private int k;

    public OrdenamientoInsercion(int[] x) {
        this.x = x;
        k = this.x.length;
    }

    public void ordenar() {
        for (int i = 1; i < x.length; i++) {
            int auxliar = x[i];
            int k = i - 1;
            while ((k >= 0) && (auxliar > x[k])) {
                x[k + 1] = x[k];
                k--;
            }
            x[k + 1] = auxliar;
        }
        System.out.println();
    }
    public void imprimir (){
      for (int j=0;j<=k-1;j++){
        System.out.print(" "+x[j]);
    }
    System.out.println();
    }
}