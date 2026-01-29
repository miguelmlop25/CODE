package P01_Fundamentos;
/*
    Programa para probar los operadores de incremento y decremento
**/
public class OperadoresIncrementoDecremento {
    public static void main(String[] args) {
        int x=5, y;
        System.out.println("x: " + x); //5
        x = x + 1;
        System.out.println("x: " + x); //6
        x++;
        System.out.println("x: " + x); //7
        x++;
        System.out.println("x: " + x); //8

        y=x;
        System.out.println("y: " + y); //8
        y--;
        System.out.println("y " + y); //7
        y--;
        System.out.println("y: " + y); //6
    }
}
