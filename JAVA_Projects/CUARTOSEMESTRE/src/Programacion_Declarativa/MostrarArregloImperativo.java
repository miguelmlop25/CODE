package Programacion_Declarativa;

import java.util.stream.IntStream;

public class MostrarArregloImperativo {
    public static void main(String[] args) {
        int[] valores = {3, 10, 6, 14, 8, 25, 9, 7};
        for (int i=0; i<valores.length; i++) {
            System.out.printf("%d ", valores[i]);
        }

        System.out.println();
        //Programacion declarativa
        IntStream.of(valores)
                .forEach(valor -> System.out.printf("%d ", valor));

    }
}
