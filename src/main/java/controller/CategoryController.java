package controller;

import java.util.List;
import java.util.Scanner;
import service.CategoryService;
import model.Category;
public class CategoryController {
    private CategoryService categoryService;
    private Scanner scanner;

    public CategoryController(CategoryService categoryService, Scanner scanner) {
        this.categoryService = categoryService;
        this.scanner = scanner;
    }

    public void viewCategories() {
        List<Category> categories = categoryService.getAllCategories();
        System.out.println("Categories:");
        for (Category category : categories) {
            System.out.println(category.getId() + ". " + category.getName());
        }
    }

    public void addCategory() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();
        Category category = new Category(0, name);
        categoryService.addCategory(category);
        System.out.println("Category added successfully!");
    }

    public void updateCategory() {
        System.out.print("Enter category id: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new category name: ");
        String name = scanner.nextLine();
        Category category = new Category(id, name);
        categoryService.updateCategory(category);
        System.out.println("Category updated successfully!");
    }

    public void deleteCategory() {
        System.out.print("Enter category id: ");
        int id = Integer.parseInt(scanner.nextLine());
        categoryService.deleteCategory(id);
        System.out.println("Category deleted successfully!");
    }
}