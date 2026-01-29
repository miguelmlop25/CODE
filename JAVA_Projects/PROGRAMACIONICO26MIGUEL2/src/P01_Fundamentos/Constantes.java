package P01_Fundamentos;

public class Constantes {
    public static void main(String[] args) {
        // Las constantes es para guardar el valor fijo de un elemento. No cambia
        // Guardar el valor de un producto
        final double precio = 35; // valor constante
        int cantidad = 10; // Valor variable
        // Intentar cambiar los valores
        // precio = 50; // aqui marcará error
        cantidad = 100;
        System.out.println("Precio: " + precio);
        System.out.println("Cqntidad: " + cantidad);

    }
}
