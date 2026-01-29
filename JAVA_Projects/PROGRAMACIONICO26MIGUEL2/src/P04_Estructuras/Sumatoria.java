package P04_Estructuras;

public class Sumatoria {
    public static void main(String[] args) {
        // Se quiere sumar los primeros 10 muneros (1+2+3+4+5...+10)
        // Acumulador: sirve para ir sumando valores en un ciclo
        // 1, 3, 6, 10, 15, 21, 28, 36, 45, 55
        // Cuando se hacegn sumatorias el acumulador debe empezar en cero,
        // a menos que se indique lo contrario
        int suma=0; // acumulador
        int numero=1;
        while (numero<=10) {
            suma=suma + numero;
            numero++;
        }
        System.out.println("la suma de los números del 1 al 10 es: "+ suma);
    }
}
