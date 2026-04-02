package com.budget.budgetdemoapp.services;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;

    public Budget createBudget(String name, double amount, String userId,double spent) {
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("wrong input");
        }
        if(userId == null || userId.isEmpty()){
            throw new IllegalArgumentException("invalid userId");
        }
        if(amount <= 0){
            throw new IllegalArgumentException("invalid amount");
        }

        Budget budget = new Budget(name, amount, userId, spent);
        return budgetRepository.save(budget);

    }


    public double getRemainingBalance(String budgetId) {
        Budget budget = budgetRepository.findById(budgetId)
                .orElseThrow(()-> new RuntimeException("invalid budgetId"));

        return budget.getAmount() - budget.getSpent();

    }
}
