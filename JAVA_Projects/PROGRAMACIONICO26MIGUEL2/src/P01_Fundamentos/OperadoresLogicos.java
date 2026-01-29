package P01_Fundamentos;
/*
* Este programa servirá para mostrar las funciones de los operadores lógicos
* AND, OR, NOT
 */
public class OperadoresLogicos {
    public static void main(String[] args) {
        // (1 > 0) y (3 = 3)
        System.out.println("¿(1 es mayor que 0) y (3 es igual a 3)?: "+
                ((1 > 0) && (3 == 3)));

        // NO PRUEBA (PRUEBA es un valor lógico falso)
        boolean PRUEBA=false;
        System.out.println("Negación de PRUEBA: " + (!PRUEBA));

        // (0 < 5) o (0 >5)
        System.out.println("¿(0 es menor que 5) o (0 es mayor que 5)?: " +
                ((0 < 5) || (0 >5)));

        // (5 <= 7) y (2 > 4)
        System.out.println("¿(5 es menor o igual a 7) y (2 es mayor a 4)?"+
                ((5 <= 7) && (2 > 4)));

        // NO (5 <> 5)
        System.out.println("¿Cuál es la negación de (5 diferente de 5)?" +
                (! (5!= 5)));

        // (numero = 1) o (7 >= 4) (numero es una variable entera de valor 5.)
        int numero=5;
        System.out.println("¿(numero es igual a 1) o (7 es mayor o igual que 4)?: "+
                ((numero == 1) || (7 >= 4)));
    }
}
