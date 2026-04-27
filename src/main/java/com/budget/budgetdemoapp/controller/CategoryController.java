package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.Category;
import com.budget.budgetdemoapp.data.model.repository.CategoryRepository;
import com.budget.budgetdemoapp.services.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final SessionService sessionService;

    @PostMapping
    public Category createCategory(@RequestBody Category category,
                                   @RequestHeader("X-Session-Token") String token) {
        String userId = getUserIdFromToken(token);
        category.setUserId(userId);
        return categoryRepository.save(category);
    }

    @GetMapping
    public List<Category> getAllCategories(@RequestHeader("X-Session-Token") String token) {
        String userId = getUserIdFromToken(token);
        return categoryRepository.findByUserId(userId);
    }

    @GetMapping("/{budgetId}/categories")
    public List<Category> getCategoryByBudgetId(@PathVariable String budgetId) {
        return categoryRepository.findByBudgetId(budgetId);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable String id) {
        categoryRepository.deleteById(id);
    }

    private String getUserIdFromToken(String token) {
        return sessionService.validateSession(token)
                .orElseThrow(() -> new RuntimeException("Invalid or expired session"))
                .getUserId();
    }
}