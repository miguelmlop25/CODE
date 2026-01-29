import java.util.Scanner;

public class Practica{
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int [] numeros = {845,152,231,125,555,122,555,385,541,757};
        Scanner leer = new Scanner(System.in);
        boolean existe= false;

        System.out.println("ingrese el numero de cuenta bancaria");
        int numBuscado = leer.nextInt();

        for(int b = 0; b < numeros.length; b++){

            if(numeros[b]==numBuscado){

                System.out.println("el numero es valido "+(b+0));
                break;
            }
            if(b == numeros.length-1){
                existe = true;
            }
        }
        if(existe==true){

            System.out.println("el numero no es valido");
        }
    }
}
