package COMPILADORES;

public class CodigoBase {
    public static void main(String[] args) {
        int variable1 = 10;
        int variable2 = 20;
        int variable3 = 30;
        int resultado = 0;
        int resultado2 = 0;

        if (variable1 > variable2) {
            resultado = variable1 + variable2;
            System.out.println("La suma de variable1 y variable2 es: " + resultado);
        }
        if ((variable1 + 10) ==  variable2){
            resultado2 = variable1 + variable2;
            System.out.println("variable1 y variable2 son iguales, y la suma es: "+ resultado2);
        }
        if (variable3>0 || variable1>0){
            resultado = variable3 + variable1;
            System.out.println("La variable3 ó la variable1 es un número positivo, sumadas son: " + resultado);
        }
        if (variable1==10 && variable3==30) {
            resultado = variable1 + variable3 + variable2 + variable1 + variable2;
            System.out.println("La suma de variables es: " + resultado);
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("Iteración " + (i + 1));
        }

        while (resultado <= 100) {
            resultado *= 2;
            System.out.println("Resultado actual: " + resultado);
        }

        switch (resultado) {
            case 1:
                System.out.println("Resultado es igual a 50");
                break;
            case 2:
                System.out.println("Resultado es igual a 100");
                break;
            default:
                System.out.println("Resultado es diferente de 50 y 100");
        }
    }
}
