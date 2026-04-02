package com.budget.budgetdemoapp.services;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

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

    public Budget updateBudget(String bugdetId, double newAmount) {
        Budget budget = budgetRepository.findById(bugdetId)
                .orElseThrow(()-> new RuntimeException("invalid bugdetId"));

        if(newAmount <= 0){
            throw new IllegalArgumentException("Amount must be more than 0");
        }
        budget.setAmount(newAmount);
        return budgetRepository.save(budget);
    }

    public List<Budget> getAllBudgets(String userId) {
        if(userId == null || userId.isEmpty()){
            throw new IllegalArgumentException("userId cannot be empty");
        }
        List<Budget> budgets = budgetRepository.findByUserId(userId);
        if(budgets.isEmpty()){
            throw new RuntimeException("No budget found for this user");
        }

        return budgets;
    }

    public Object addExpense(String budgetId, double newExpenseAmount) {
        Budget budget = budgetRepository.findById(budgetId)
                .orElseThrow(()-> new RuntimeException("Budget not found"));

        if(newExpenseAmount <= 0){
            throw new IllegalArgumentException("Amount must be more than 0");
        }

        double remainingAmount = newExpenseAmount - budget.getAmount();
        if(newExpenseAmount > remainingAmount){
            throw new IllegalArgumentException("expenseAmount cannot be greater than the remaining amount");
        }
        budget.setSpent(budget.getSpent() + newExpenseAmount);
        return budgetRepository.save(budget);
    }
}
