package P03_Clases.EjercicioRectangulo;

public class PruebaRectangulo {
    public static void main(String[] args) {
        Rectangulo r1=new Rectangulo();
        r1.establecerLongitud(10);
        System.out.println("La longitud del rectangulo es "+ r1.obtenerLongitud());
        // Establecer y obtener la anchura del rectángulo

        r1.establecerAnchura(5);
        System.out.println("La anchura del rectangulo es "+ r1.obtenerAnchura());
        double area=r1.obtenerArea();
        System.out.println("El área del rectangulo es "+ area);

    }
}
