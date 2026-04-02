package com.budget.budgetdemoapp;

import com.budget.budgetdemoapp.data.model.repository.Budget;
import com.budget.budgetdemoapp.data.model.repository.BudgetRepository;
import com.budget.budgetdemoapp.services.BudgetService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

@RequiredArgsConstructor
public class BudgetServiceTest {
    @Mock
    BudgetRepository budgetRepository;

    @InjectMocks
    BudgetService budgetService;

    @Test
    void TesttoCreateBudgetsuccessfully() {
        Budget budget = new Budget("january-Budget", 2000, "user1234",0.0);
        when(budgetRepository.save(any(Budget.class))).thenReturn(budget);
        Budget result = budgetService.createBudget("january-Budget", 2000, "user1234", 0.0);

        assertNotNull(result);
        assertEquals("january-Budget", result.getName());
        assertEquals(2000, result.getAmount());
        assertEquals("user1234", result.getUserId());
    }

    @Test
    void shouldCalculateRemainingBalanceCorrectly() {
        Budget budget= new Budget("january-Budget",2000, "user1234",0.0);
        budget.setSpent(500);
        when(budgetRepository.findById("budget1234")).thenReturn(Optional.of(budget));
        double remainingBalance = budgetService.getRemainingBalance("budget1234");

        assertEquals(1500.0, remainingBalance);

    }

    @Test
    void shouldUpdateBudgetAmountSuccessfully() {
        Budget budget = new Budget("january-Budget", 2000, "user1234",0.0);
        budget.setId("budget1234");

        Budget updatedBudget = new Budget("january-Budget", 3000, "user1234",0.0);
        updatedBudget.setId("budget1234");
        when(budgetRepository.findById("budget1234")).thenReturn(Optional.of(budget));
        when(budgetRepository.save(any(Budget.class))).thenReturn(updatedBudget);

        Budget result = budgetService.updateBudget("budget1234", 3000.0);

        assertNotNull(result);
        assertEquals(3000.0, result.getAmount());
        verify(budgetRepository, atLeastOnce()).findById("budget1234");
    }

    @Test
    void shouldGetAllBudgetsForUser() {
        Budget budget1 = new Budget();
        budget1.setId("1");
        budget1.setName("january-Budget");

        Budget budget2 = new Budget();
        budget2.setId("2");
        budget2.setName("Transport-Budget");

        List<Budget> budgets = List.of(budget1, budget2);
        when(budgetRepository.findByUserId("1")).thenReturn(budgets);

        List<Budget> result = budgetService.getAllBudgets("1");

        assertNotNull(result);
        assertEquals(2,  result.size());
        verify(budgetRepository, atLeastOnce()).findByUserId("1");
    }
    @Test
    void shouldThrowWhenExpenseExceedsBudget() {
        Budget budget = new Budget("January-Budget", 2000, "user1234",0.0);
        budget.setId("budget1234");

        when(budgetRepository.findById("budget1234")).thenReturn(Optional.of(budget));

        assertThrows(RuntimeException.class, () ->
                budgetService.addExpense("budget1234", 2500.0)
        );
        verify(budgetRepository, never()).save(any(Budget.class));
    }
    }

