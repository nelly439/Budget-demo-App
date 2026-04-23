package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.services.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/budgets")

@CrossOrigin(origins = "http://localhost:5173")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @PostMapping
    Budget createBudget(@RequestBody Budget budget) {
        return budgetService.createBudget(budget);
    }

    @GetMapping("/{id}")
    Budget getBudgetById(@PathVariable String id) {
        return budgetService.getBudgetById(id);
    }

    @GetMapping
    public List<Budget> getAllBudgets() {
        return budgetService.getAllBudgets();
    }

    @DeleteMapping("/{id}")
    void deleteBudgetById(@PathVariable String id) {
        budgetService.deleteBudget(id);
    }
}
