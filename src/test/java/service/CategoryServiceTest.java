
package service;

import model.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.CategoryRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    private Category sample;

    @BeforeEach
    void setUp() {
        sample = new Category(1, "Science");
    }

    @Test
    void getAllCategories_returnsListFromRepository() {
        when(categoryRepository.getAllCategories()).thenReturn(Arrays.asList(sample));
        List<Category> result = categoryService.getAllCategories();
        assertEquals(1, result.size());
        assertEquals("Science", result.get(0).getName());
        verify(categoryRepository, times(1)).getAllCategories();
    }

    @Test
    void addCategory_callsRepositoryWithSameObject() {
        categoryService.addCategory(sample);
        ArgumentCaptor<Category> captor = ArgumentCaptor.forClass(Category.class);
        verify(categoryRepository).addCategory(captor.capture());
        assertEquals("Science", captor.getValue().getName());
    }

    @Test
    void getCategoryById_delegatesAndReturns() {
        when(categoryRepository.getCategoryById(1)).thenReturn(sample);
        Category c = categoryService.getCategoryById(1);
        assertNotNull(c);
        assertEquals(1, c.getId());
        verify(categoryRepository).getCategoryById(1);
    }

    @Test
    void updateCategory_forwardsToRepository() {
        categoryService.updateCategory(sample);
        verify(categoryRepository).updateCategory(sample);
    }

    @Test
    void deleteCategory_forwardsToRepository() {
        categoryService.deleteCategory(99);
        verify(categoryRepository).deleteCategory(99);
    }
}
