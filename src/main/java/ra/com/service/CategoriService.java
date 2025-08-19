package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.entity.Category;
import ra.com.repository.CategoryRepo;

import java.util.List;

@Service
public class CategoriService {

    @Autowired
    CategoryRepo categoryRepo;

    public List<Category> findAll(){
        return categoryRepo.findAll();
    }

    public Category findCategoriById(long id){
        return categoryRepo.findCategoryById(id);
    }

    public boolean addCategory(Category category){
        return categoryRepo.addCategori(category);
    }

    public boolean updateCategory(Category category){
        return categoryRepo.updateCategori(category);
    }

    public boolean deleteCategory(long id){
        return categoryRepo.deleteCategory(id);
    }
}
