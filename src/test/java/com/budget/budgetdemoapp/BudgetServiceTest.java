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
    void TesttoCreateBudgetSavesuccessfully() {
        Budget budget = new Budget("001", 5000.0);
        when(budgetRepository.save(any(Budget.class)))
                .thenReturn(budget);

        Budget result = budgetService.createBudget(budget);

        assertEquals("001", result.getId());
        assertEquals(5000.0, result.getTotalAmount());
        verify(budgetRepository, times(1)).save(budget);
    }

    @Test
    void testGetBudgetbyId() {
        Budget budget = new Budget("001", 5000.0);

        when(budgetRepository.findById("001"))
                .thenReturn(Optional.of(budget));

        Budget result = budgetService.getBudgetById("001");

        assertEquals("001", result.getId());
    }

    @Test
    void testToGetAllBudgets() {
        when(budgetRepository.findAll())
                .thenReturn(List.of(new Budget("001", 5000.0), new Budget("002", 6000.0)));
        List<Budget> result = budgetService.getAllBudgets();

        assertEquals(2, result.size());
    }

    @Test
    void testDeleteBudget(){
        Budget budget = new Budget("001", 5000.0);
        budgetService.deleteBudget("001");
        verify(budgetRepository, times(1)).deleteById("001");

    }

}

