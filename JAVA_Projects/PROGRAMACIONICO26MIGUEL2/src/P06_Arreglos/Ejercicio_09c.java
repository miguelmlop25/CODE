package P06_Arreglos;

public class Ejercicio_09c {
    public static void main (String[] args) {
        double[] voltios={11.95, 16.32, 12.15, 8.22, 15.98, 25.22, 13.54,
                6.46, 17.59};

        for (int i=0; i<9; i++){
            System.out.print("\t\t"+ voltios[i]);
            if ((i+1) % 3==0){
                System.out.println();
            }
        }
    }
}
