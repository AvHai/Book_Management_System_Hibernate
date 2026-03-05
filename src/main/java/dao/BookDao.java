package dao;

import java.util.List;

import com.Book;

public interface BookDao {

    void addBook(Book book);

    List<Book> viewAllBooks();

    void updateBookPrice(int id,double price);

    void deleteBook(int id);

    Book getBookByTitle(String title);
}