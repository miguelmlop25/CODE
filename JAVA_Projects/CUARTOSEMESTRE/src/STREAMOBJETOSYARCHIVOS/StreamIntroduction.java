package STREAMOBJETOSYARCHIVOS;

import java.util.List;
import java.util.stream.Collectors;
public class StreamIntroduction {
    public static void main(String[] args) {
        // Recuperar los datos de un archivo de texto
        Archivo archivox = new Archivo("books.txt");
        archivox.crearArchivo();
        List<Book> books = archivox.leerDeArchivo();
        // How do you print the list of books
        System.out.println("Book list");
        books.forEach(System.out::println);
        imprimirLinea();
        // Mostrar los libros que sean de genero romance y cuyo rating
        // sea mayor a 3. El resultado se guarda en una lista
        List<Book> popularRomanticBooks = books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase("Romance"))
                .filter(book -> book.getRating() > 3)
                .collect(Collectors.toList());
        // Lista de libros de romance y con rating mayor a 3 (Poner en ingles)
        System.out.println("List of Romance books with a rating greater than 3: ");
        popularRomanticBooks.forEach(book -> System.out.println(book));
        imprimirLinea();
        // Ejercicio: Mostrar los libros que sean de Horror cuyo rating
        // sea menor que 3. Guardar en una lista y mostrarla
        List<Book> popularHorrorBooks = books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase("Horror"))
                .filter(book -> book.getRating() < 3)
                .collect(Collectors.toList());
        System.out.println("List of Horror books and with rating less than 3: ");
        popularHorrorBooks.forEach(book -> System.out.println(book));
        imprimirLinea();
        // Mostrar los libros que sean del autor "Paulo Coelho"
        List<Book> PauloBooks = books.stream()
                .filter(book -> book.getAuthor().equals("Paulo Coelho"))
                .collect(Collectors.toList());
        System.out.println("List of books by the author Paulo Coelho");
        PauloBooks.forEach(System.out::println);
        imprimirLinea();
        // De los libros, mostrar solo el nombre del autor cuyo rating sea mayor que 3
        System.out.println("Authors whose rating is greater than 3");
        books.stream()
                .filter(book -> book.getRating() > 3)
                .map(book -> book.getAuthor())
                .forEach(System.out::println);
        imprimirLinea();
        // Conseguir el rating máximo de toda la lista de libros
        double maxRating = books.stream()
                .mapToDouble(book -> book.getRating())
                .max().getAsDouble();
        System.out.printf("Max Rating: %.2f", maxRating);
        imprimirLinea();
        // Sacar el promedio de ratings
        double averageRating = books.stream()
                .mapToDouble(book -> book.getRating())
                .average().orElseThrow(IllegalStateException::new);
        System.out.println("Average ratings: " + averageRating);
        imprimirLinea();
        double totalRating = books.stream()
                .mapToDouble(book -> book.getRating())
                .reduce(0, (total, rating) -> total + rating);
        int cuentaRatings = (int) books.stream()
                .count();
        System.out.printf("Suma de ratings de libros: %.2f%n", totalRating);
        System.out.printf("Cuenta de ratings de libros: %d%n", cuentaRatings);
        System.out.printf("Promedio de ratings: %.2f%n", (totalRating / cuentaRatings));
    }
    public static void imprimirLinea() {
        System.out.println();
        System.out.println("----------------------------------------------------------");
    }
}