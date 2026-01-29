package P01_Fundamentos;

/*
 * Programa elaborado por Miguel Monroy López
 * Este programa utiliza la clase Math para realizar cálculos matemáticos
 * */
public class ClaseMath {
    public static void main(String[] args) {
        System.out.println("33 mod 6: " + (33 % 6));
        System.out.println("47 mod 9: " + (47 % 9));
        System.out.println("34 mod 10: " + (34 % 10));
        System.out.println("112 mod 2: " + (112 % 2));
        System.out.println("25801 mod 2: " + (25801 % 2));

        double raiz81=Math.sqrt(81); // raiz(81)
        double resultado = Math.pow(5,2); // 5 2
        System.out.println("Raiz de 81: " + raiz81);
        System.out.println("5 elevado al cuadrado: " + resultado);

        double maximo=Math.max(300, 400);
        System.out.println("Máximo entre 300 y 400: " + maximo);


    }
}
