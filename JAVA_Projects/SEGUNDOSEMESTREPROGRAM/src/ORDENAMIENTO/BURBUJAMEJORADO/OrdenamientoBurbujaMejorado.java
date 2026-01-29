package ORDENAMIENTO.BURBUJAMEJORADO;

public class OrdenamientoBurbujaMejorado {
    private int [] x;
    private int N;

    public OrdenamientoBurbujaMejorado (int[] x ){
        this.x =x;
        N=this.x.length;
    }
    public void ordenar(){
        int aux, k;
        boolean sw;
        for(int i=1; i<=N-1; i++){
            aux= x[i];
            k=i-1;
            sw=false;
            while(!(sw)&&(k>=0)){
                if(aux < x[k]){
                    x[k+1]=x[k];
                    k=k-1;
                }
                else {
                    sw =true;
                }
            }
            x[k+1]=aux;
        }
    }
    public void imprimir (){
        for (int i=0;i<=N-1;i++){
            System.out.print(" "+x[i]);
        }
        System.out.println();
    }
}