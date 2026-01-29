package EJERCICIODAO.dao;

import EJERCICIODAO.ejrcmodel.Books;
import java.util.List;

public interface BookDao {

    List<Books> getAllBooks();
    Books getBookByIsbn(int isbn);
    void saveBook(Books book);
    void deleteBook(Books book);
}