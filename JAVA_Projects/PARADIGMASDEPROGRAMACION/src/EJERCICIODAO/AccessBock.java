package EJERCICIODAO;

import EJERCICIODAO.dao.BookDao;
import EJERCICIODAO.daoimpl.BookDaoImpl;
import EJERCICIODAO.ejrcmodel.Books;

class AccessBook {

    public static void main(String[] args) {

        BookDao bookDao = new BookDaoImpl();

        for (Books book : bookDao.getAllBooks()) {
            System.out.println("Book ISBN : " + book.getIsbn());
            System.out.println("Book name : " + book.getBookName());
            System.out.println("");
        }

        //update student
        Books book = bookDao.getAllBooks().get(1);
        book.setBookName("Algorithms");
        bookDao.saveBook(book);
    }
}