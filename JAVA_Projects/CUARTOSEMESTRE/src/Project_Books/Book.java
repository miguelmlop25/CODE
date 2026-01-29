package Project_Books;

public class Book {
    private String name;
    private String autor;
    private String genre;
    private double rating;

    public Book(String name, String autor, String genre, double rating) {
        this.name = name;
        this.autor = autor;
        this.genre = genre;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenre() {
        return genre;
    }

    public double getRating() {
        return rating;
    }

    public String toString() {
        return "Book{" +
                "name='" + name + '\'' + ", autor='" + autor + '\'' +
                ", genre='" + genre + '\'' + ", rating=" + rating +
                '}';
    }
}
