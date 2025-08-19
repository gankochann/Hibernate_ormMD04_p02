package ra.com.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.com.entity.Category;

import java.util.List;

@Repository
public class CategoryRepo {

    @Autowired
    SessionFactory sessionFactory;

    public List<Category> findAll(){
        Session session = sessionFactory.openSession();
        List<Category> list = session.createQuery("select c from Category c", Category.class).list();
        return list;
    }

    public Category findCategoryById(long id){
        Session session = sessionFactory.openSession();
        Category category = session.get(Category.class,id);
        return category;
    }

    public boolean addCategori(Category category){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            session.save(category);
            session.getTransaction().commit();
        }catch (Exception e){
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }
        return true;
    }

    public boolean updateCategori(Category category){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
            session.update(category);
            session.getTransaction().commit();
        }catch (Exception e){
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }
        return true;
    }

    public boolean deleteCategory(long id){
        Session session = sessionFactory.openSession();
        try {
            session.beginTransaction();
           Category category = findCategoryById(id);
           session.delete(category);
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
