package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.Session;
import com.budget.budgetdemoapp.services.BudgetService;
import com.budget.budgetdemoapp.services.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/budgets")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;
    private final SessionService sessionService;

    @PostMapping
    public Budget createBudget(@RequestBody Budget budget,
                               @RequestHeader("X-Session-Token") String token) {
        String userId = getUserIdFromToken(token);
        budget.setUserId(userId);
        return budgetService.createBudget(budget);
    }

    @GetMapping
    public List<Budget> getAllBudgets(@RequestHeader("X-Session-Token") String token) {
        String userId = getUserIdFromToken(token);
        return budgetService.getBudgetsByUserId(userId);
    }

    @GetMapping("/{id}")
    public Budget getBudgetById(@PathVariable String id) {
        return budgetService.getBudgetById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBudget(@PathVariable String id) {
        budgetService.deleteBudget(id);
    }

    private String getUserIdFromToken(String token) {
        return sessionService.validateSession(token)
                .orElseThrow(() -> new RuntimeException("Invalid or expired session"))
                .getUserId();
    }
}