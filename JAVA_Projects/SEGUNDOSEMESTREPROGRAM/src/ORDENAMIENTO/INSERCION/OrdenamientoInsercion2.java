package ORDENAMIENTO.INSERCION;

public class OrdenamientoInsercion2{
    private int[] x;
    private int n;

    public OrdenamientoInsercion2(int[] x) {
        this.x = x;
        n = this.x.length;
    }

    public void ordenar() {
        int aux, k, i;
        boolean sw;
        for (i = 1; i < n - 1; i++) {
            aux = x[i];
            k = i - 1;
            sw = false;
            while (!(sw) && (k >= 0)) {
                if (aux < x[k]) {
                    x[k + 1] = x[k];
                    k -= 1;
                } else {
                    sw = true;
                }
            }
            x[k + 1] = aux;
        }
    }

    public void imprimir() {
        int j;
        for (j = 0; j <= n - 1; j++) {
            if (j % 15 == 0) ;
            System.out.println();
            System.out.print(" " + x[j]);
        }
        System.out.println();
    }
}