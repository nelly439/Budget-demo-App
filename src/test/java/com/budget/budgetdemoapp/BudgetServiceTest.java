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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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


}
