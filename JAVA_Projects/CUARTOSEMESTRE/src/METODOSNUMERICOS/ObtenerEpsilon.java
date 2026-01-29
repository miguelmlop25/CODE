package METODOSNUMERICOS;

public class ObtenerEpsilon {
    public static void main(String[] args) {
        float epsilon = 1.0f;
        while (1.0f + (epsilon / 2.0f) != 1.0f) {
            epsilon /= 2.0f;
        }
        System.out.println("El epsilon es: " + epsilon);
    }
}
