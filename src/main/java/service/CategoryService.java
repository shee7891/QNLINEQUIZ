package service;
import java.util.List;
import repository.CategoryRepository;
import model.Category;

public class CategoryService {
    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.getAllCategories();
    }

    public void addCategory(Category category) {
        categoryRepository.addCategory(category);
    }

    public Category getCategoryById(int id) {
        return categoryRepository.getCategoryById(id);
    }

    public void updateCategory(Category category) {
        categoryRepository.updateCategory(category);
    }

    public void deleteCategory(int id) {
        categoryRepository.deleteCategory(id);
    }
}
