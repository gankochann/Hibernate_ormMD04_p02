package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.entity.Book;
import ra.com.entity.Category;
import ra.com.repository.BookRepo;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;


    public List<Book> findAll(){
        return bookRepo.findAll();
    }

    public Book findbookById(long id){
        return bookRepo.findBookById(id);
    }

    public boolean addBook(Book book){
        return bookRepo.addBook(book);
    }

    public boolean updateBook(Book book){
        return bookRepo.updateBook(book);
    }

    public boolean deleteBook(long id){
        return bookRepo.deleteBook(id);
    }
}
