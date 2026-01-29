package Project_Books;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamIntroduction {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book("The alchemist", "Paulo Coelho", "Adventure", 4.4 ));
        books.add(new Book("The notebook", "Nicholas Sparks", "Romance", 4.1));
        books.add(new Book("Horror Cocktail", "Robert Bloch", "Horror", 2.6));
        books.add(new Book("House of Leaves", "Mark Danielewski", "Horror", 4.0));
        System.out.println();


        // Imprimir con un ciclo for
        for (int i=0; i<books.size(); i++){
            System.out.println(books.get(i).toString());
        }
        // Imprimir xon forEach
        System.out.println();
        // How do you print the list
        books.forEach(System.out::println);
        // Imprimir con Lamda
        System.out.println();
        books.forEach(book -> System.out.println(book));

        // Mostrar los libros que sean de genero romance y cuyo reting
        // Sea mayor a 3. El resultado se guarda en una lista

        List<Book> popularRomanticBooks = books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase("Romance"))
                .filter(book -> book.getRating() > 3)
                .collect(Collectors.toList());

        // Lista de libros de romance y con rating mayor a 3 (Poner en ingles)
        System.out.println();
        popularRomanticBooks.forEach(book -> System.out.println(book));


        // Ejercicio: Mostrar los libros que sean de Horror cuyo rating
        // sea menor que 3. Guardar en una lista y mostrarla
        List<Book> popularHorrorBooks = books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase("Horror"))
                .filter(book -> book.getRating() < 3)
                .collect(Collectors.toList());
        System.out.println();
        popularHorrorBooks.forEach(book -> System.out.println(book));


        // Mostrar los libros que sean del autor "Paulo Coelho"
        List<Book> PauloBooks = books.stream()
                .filter(book -> book.getAutor().equals("Paulo Coelho"))
                .collect(Collectors.toList());
        System.out.println();
        PauloBooks.forEach(System.out::println);

        // De los libros, mostrar el nombre del autor cuyo rating sea mayor a 3
        books.stream()
                .filter(book -> book.getRating() > 3)
                .map(book ->  book.getAutor())
                .forEach(System.out::println);

        // Conseguir el rating máximo de toda la lista de libros
        double maxRating = books.stream()
                .mapToDouble(book-> book.getRating())
                .max().getAsDouble();
        System.out.printf("Max rating: %.2f", maxRating);

        // Sacar el promedio de ratings
        double promedioRating = books.stream()
                .mapToDouble(book -> book.getRating())
                .average().orElseThrow(IllegalStateException::new);
    }
}
