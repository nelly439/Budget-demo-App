package com.budget.budgetdemoapp.services;


import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import com.budget.budgetdemoapp.data.model.repository.Category;
import com.budget.budgetdemoapp.data.model.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServices {
    private CategoryRepository categoryRepository;
    private BudgetRepository budgetRepository;

    public Category createCategory(String budgetId, String food, String id) {
            Category category = new Category();
            category.setBudgetId(budgetId);
            category.setName(food);
            category.setId(id);

            return categoryRepository.save(category);
    }

    public List<Category> getCategoryByBudgetId(String BudgetId) {
        return categoryRepository.findByBudgetId(BudgetId);
    }

    public void deleteCategoryById(String id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found");
        }
        categoryRepository.deleteById(id);
    }
}
