package ra.com.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.com.entity.Book;
import ra.com.entity.Category;

import java.util.List;
@Repository
public class BookRepo {

    @Autowired
    private SessionFactory sessionFactory;
    public List<Book> findAll(){
        Session session = sessionFactory.openSession();
        List<Book> list = session.createQuery("select b from Book b", Book.class).list();
        return list;
    }

    public Book findBookById(long id){
        Session session = sessionFactory.openSession();
        Book book = session.get(Book.class,id);
        return book;
    }

    public boolean addBook(Book book){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            session.save(book);
            session.getTransaction().commit();
        }catch (Exception e){
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }
        return true;
    }

    public boolean updateBook(Book book){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            session.update(book);
            session.getTransaction().commit();
        }catch (Exception e){
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }
        return true;
    }

    public boolean deleteBook(long id){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            Book book = findBookById(id);
            session.delete(book);
            session.getTransaction().commit();
        }catch (Exception e){
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }
        return true;
    }
}
