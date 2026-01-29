package P04_Estructuras;

public class Numeros30ACero {
    public static void main(String[] args) {
        // de 30 a 0: decrementando de 3 en 3
        int numero = 30;
        while (numero >= 0) {
            System.out.print(" " + numero);
            numero = numero - 3;
        }
    }
}
