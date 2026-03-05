package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.Book;

public class BookDaoImpl implements BookDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
    EntityManager em =  emf.createEntityManager();

    public void addBook(Book book) {

        EntityTransaction et = em.getTransaction();
        et.begin();

        em.persist(book);

        et.commit();
    }

    public List<Book> viewAllBooks() {

        Query q = em.createQuery("from Book");

        return q.getResultList();
    }

    public void updateBookPrice(int id,double price) {

        EntityTransaction et = em.getTransaction();
        et.begin();

        Query q = em.createQuery(
        "update Book b set b.price=?1 where b.id=?2");

        q.setParameter(1, price);
        q.setParameter(2, id);

        q.executeUpdate();

        et.commit();
    }

    public void deleteBook(int id) {

        EntityTransaction et = em.getTransaction();
        et.begin();

        Book book = em.find(Book.class,id);

        if(book!=null)
            em.remove(book);

        et.commit();
    }

    public Book getBookByTitle(String title) {

        Query q = em.createQuery(
        "select b from Book b where b.title=?1");

        q.setParameter(1,title);

        try {
            return (Book) q.getSingleResult();
        }
        catch (Exception e) {
            return null;
        }
    }
}