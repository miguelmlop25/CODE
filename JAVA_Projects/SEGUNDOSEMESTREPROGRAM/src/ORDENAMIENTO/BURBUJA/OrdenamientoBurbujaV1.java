package ORDENAMIENTO.BURBUJA;

public class OrdenamientoBurbujaV1 {
    private int[] x;
    private int N;
    public OrdenamientoBurbujaV1(int[] x) {
        this.x = x;
        N = this.x.length;
    }
    public void ordenar() {
        int aux;
        for (int i = 0; i <= N - 2; i++) {
            for (int j = 0; j <= N - 2; j++) {
                if (x[j] > x[j + 1]) {
                    aux = x[j];
                    x[j] = x[j + 1];
                    x[j + 1] = aux;
                }
            }
        }
    }
    public void imprimir() {
        for (int j = 0; j <= N - 1; j++) {
            System.out.print(" " + x[j]);
        }
        System.out.println();
    }
}