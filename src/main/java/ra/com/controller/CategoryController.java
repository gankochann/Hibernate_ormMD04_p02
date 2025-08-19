package ra.com.controller;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.entity.Category;
import ra.com.service.CategoriService;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoriService categoriService;

    @GetMapping("/findall")
    public String findAll(Model model){
        List<Category> list = categoriService.findAll();
        model.addAttribute("list", list);
        return "categories";
    }

    @GetMapping("/init")
    public String showFormAdd(Model model){
        Category category = new Category();
        model.addAttribute("category", category);
        return "addCategori";
    }

    @PostMapping("/add")
    public String addCategori(Category category){
        boolean result = categoriService.addCategory(category);
        if(result){
            return "redirect:/category/findall";
        }
        else {
            return "error";
        }
    }

    @GetMapping("/edit")
    public String showFormUpdate(Model model, long id){
        Category category = categoriService.findCategoriById(id);
        model.addAttribute("category", category);
        return "editCategori";
    }

    @PostMapping("/update")
    public String updateCategory(Category category){
        boolean result = categoriService.updateCategory(category);
        if(result){
            return "redirect:/category/findall";
        }else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String deleteCategory(long id){
        boolean result = categoriService.deleteCategory(id);
        if(result){
            return "redirect:/category/findall";
        }else {
            return "error";
        }
    }

}
