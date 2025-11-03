package repository;

import java.util.List;
import model.Category;

public interface CategoryRepository {
    List<Category> getAllCategories();
    void addCategory(Category category);
    Category getCategoryById(int id);
    void updateCategory(Category category);
    void deleteCategory(int id);
}