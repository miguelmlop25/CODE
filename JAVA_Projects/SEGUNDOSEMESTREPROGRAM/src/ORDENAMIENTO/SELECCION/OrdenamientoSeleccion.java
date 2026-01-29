package ORDENAMIENTO.SELECCION;

public class OrdenamientoSeleccion{
    private int [] x;
    private int N;

    public OrdenamientoSeleccion(int[] x){
        this.x = x;
        N = this.x.length;
    }
    public void ordenar() {
        int aux,k;
        for(int i = 0; i<=N-2; i++){
            aux = x[i];
            k = i;
            for(int j =i; j<=N-1; j++){
                if(x[j]< aux){
                    aux = x[j];
                    k=j;
                }
            }
            x[k] = x[i];
            x[i] = aux;
        }
    }
    public void imprimir (){
        for (int j = 0; j <= N -1; j++){
            System.out.print(" " + x[j]);
        }
        System.out.println();
    }
}