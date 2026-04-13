package com.budget.budgetdemoapp;


import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import com.budget.budgetdemoapp.data.model.repository.Category;
import com.budget.budgetdemoapp.data.model.repository.CategoryRepository;
import com.budget.budgetdemoapp.services.CategoryServices;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;


@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private BudgetRepository budgetRepository;

    @InjectMocks
    CategoryServices categoryServices;

    @Test
    void CreateCategory() {
        Category category = new Category("101", "Food","001");
        when(categoryRepository.save(any(Category.class)))
                .thenReturn(category);

        Category result = categoryServices.createCategory("101", "Food","001");

        assertEquals("101", result.getId());
        assertEquals("Food", result.getName());
        assertEquals("001", result.getBudgetId());
        verify(categoryRepository, times(1)).save(any(Category.class));
    }

    @Test
    void getCategoryById() {
        Budget budget = new Budget("001", 5000);
        Category category = new Category("101", "Food","001");
        when(categoryRepository.findByBudgetId("001")).thenReturn(List.of(category));

        List<Category> result = categoryServices.getCategoryByBudgetId("001");

        assertEquals("Food", result.get(0).getName());

    }

    @Test
    void deleteCategoryById() {

        when(categoryRepository.existsById("101"))
                .thenReturn(true);

        doNothing().when(categoryRepository).deleteById("101");

        categoryServices.deleteCategoryById("101");

        verify(categoryRepository, times(1)).existsById("101");
        verify(categoryRepository, times(1)).deleteById("101");
    }


}
