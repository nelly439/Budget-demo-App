package com.budget.budgetdemoapp.services;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;



    public Budget createBudget(Budget budget) {
        return budgetRepository.save(budget);

    }


    public Budget getBudgetById(String id) {
        return budgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Budget Not Found"));
    }

    public List<Budget> getBudgetsByUserId(String userId) {
        List<Budget> budgets = budgetRepository.findByUserId(userId);
        if (budgets == null || budgets.isEmpty()) {
            return new java.util.ArrayList<>();
        }
        return budgets;
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public void deleteBudget(String id) {
        budgetRepository.deleteById(id);

    }
}
