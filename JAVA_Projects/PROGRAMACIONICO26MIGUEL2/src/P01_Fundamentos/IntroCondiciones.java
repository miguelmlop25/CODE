package P01_Fundamentos;

public class IntroCondiciones {
    public static void main(String[] args) {
        double longitud, ancho;
        longitud = 8.0;
        ancho = 5.0;
        System.out.println("¿longitud > ancho? " + (longitud > ancho));
        System.out.println("¿longitud < ancho? " + (longitud < ancho));
        System.out.println("---------------------------");
        int a = 4, b = 6, c = 4;
        System.out.println("¿b >= a? " + (b >= a)); //true
        System.out.println("¿a >= c? " + (a >= c)); //true
        System.out.println("¿a >= 5? " + (a >= 5)); //false
        System.out.println("---------------------------");
        System.out.println("¿a <= c? " + (a <= c)); //true
        System.out.println("¿b <= 10? " + (b <= 10)); //true
        System.out.println("¿b <= a? " + (b <= a)); //false
        //
        //
        System.out.println("---------------------------");
        System.out.println("¿a == 4? " + (a == 4)); //true
        System.out.println("¿a == 2? " + (a == 2)); //false
        //
        System.out.println("---------------------------");
        System.out.println("¿a != b? " + (a != b)); //true
        System.out.println("¿b != c? " + (b != c)); //true
        System.out.println("¿a != c? " + (a != c)); //false
        //

    }
}

