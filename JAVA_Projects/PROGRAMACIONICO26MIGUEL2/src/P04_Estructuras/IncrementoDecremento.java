package P04_Estructuras;

public class IncrementoDecremento {
    public static void main(String[] args) {
        int numero=4;
        System.out.println("Numero: "+ numero); //4
        // incrementar el número
        System.out.println("Incrementando numero...");
        numero++;
        System.out.println("Número: " + numero);  // 5
        numero=numero + 1;
        System.out.println("Número: " + numero);  // 6
        numero = numero + 10;
        System.out.println("Número: " + numero); // 16
        numero += 10;
        System.out.println("Número: " + numero); // 26

        // Decrementar el número
        System.out.println("Decrementando numero...");
        numero--;
        System.out.println("Número: "+ numero); // 25
        numero = numero-5;
        System.out.println("Número: "+ numero); // 20
        numero -= 5;
        System.out.println("Número: "+ numero); // 15
    }
}
