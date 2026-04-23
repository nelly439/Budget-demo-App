package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.Category;
import com.budget.budgetdemoapp.data.model.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")

@CrossOrigin(origins = "http://localhost:5173")
public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepository;

    @PostMapping
    Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @GetMapping("/{budgetId}/categories")
    public List<Category> getCategoryByBudgetId(@PathVariable String budgetId) {
        return categoryRepository.findByBudgetId(budgetId);
    }
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable String id) {
        categoryRepository.deleteById(id);
    }


}
