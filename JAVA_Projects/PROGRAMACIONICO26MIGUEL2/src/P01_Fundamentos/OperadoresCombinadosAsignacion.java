package P01_Fundamentos;

public class OperadoresCombinadosAsignacion {
    public static void main(String[] args) {
        System.out.println("Suma: " + (5+8));
        final int c=7;
        System.out.println("Resta: " + (20-c));
        double resultado= 8.0/3;
        System.out.println("Division: " + resultado);
        int d= 8;
        System.out.println("Multiplicacion: " + (d * c));

        System.out.println("--------------------------------------------------");
        double cantidad=10; // Inicializar una variable (cuando por primera vez asignamos un valor)
        double suma=0, resta=0, multiplicacion=1, division=1;
        suma = suma + cantidad;
        System.out.println("suma: " + suma); //suma: 10
        suma = suma + cantidad;
        System.out.println("suma: " + suma); //suma: 20
        suma += cantidad; // otra forma de escribirlo
        System.out.println("suma: " + suma); // suma: 30

        System.out.println("--------------------------------------------------");
        // utilizando resta y cantidad, ¿Cómo hacer que resta valga -50?
        System.out.println("resta: " + resta); //resta: 0
        resta= resta - cantidad;
        System.out.println("resta: " + resta); //resta: -10
        resta= resta - cantidad;
        System.out.println("resta: " + resta); //resta: -20
        resta= resta - cantidad;
        System.out.println("resta: " + resta); //resta: -30
        resta= resta - cantidad;
        System.out.println("resta: " + resta); //resta: -40
        resta= resta - cantidad;
        System.out.println("resta: " + resta); //resta: -50

        System.out.println("--------------------------------------------------");
        multiplicacion = multiplicacion * cantidad; // 10
        multiplicacion = multiplicacion * cantidad; // 100
        multiplicacion = multiplicacion * cantidad; // 1000
        System.out.println("multiplicacion: " + multiplicacion);

        System.out.println("--------------------------------------------------");
        division = division / cantidad; // 1.0/10 =0.1
        division /=cantidad; // 0.01
        System.out.println("division: " + division);


    }
}
