package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.entity.Book;
import ra.com.service.BookService;

import java.util.List;

@Controller
@RequestMapping("/book")
public class BookControler {

    @Autowired
    private BookService bookService;

    @GetMapping("/findall")
    public String findAll(Model model){
        List<Book> listBook = bookService.findAll();
        model.addAttribute("listBook",listBook);
        return "book";
    }

    @GetMapping("/init")
    public String showFormAddBook(Model model){
        Book book = new Book();
        model.addAttribute("book",book);
        return "addBook";
    }

    @PostMapping("/add")
    public String addBook(Book book){
        boolean result = bookService.addBook(book);
        if(result){
            return "redirect:/book/findall";
        }else {
            return "error";
        }
    }

    @GetMapping("/edit")
    public String showFormEditBook(Model model, long id){
        Book book = bookService.findbookById(id);
        model.addAttribute("book",book);
        return "editBook";
    }

    @PostMapping("/update")
    public String updateBook(Book book){
        boolean result = bookService.updateBook(book);
        if(result){
            return "redirect:/book/findall";
        }else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String deleteBook(long id){
        boolean result = bookService.deleteBook(id);
        if(result){
            return "redirect:/book/findall";
        }
        else {
            return "error";
        }
    }
}
