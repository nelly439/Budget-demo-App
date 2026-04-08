package com.budget.budgetdemoapp.data.model.repository;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@RequiredArgsConstructor
@Document(collection = "budgets")
public class Budget {
    @Id
    private String id;

    private String name;
    private double amount;
    private String userId;
    private double spent;


    public Budget(String name, double amount, String userId, double spent) {
        this.name = name;
        this.amount = amount;
        this.userId = userId;
        this.spent = spent;
    }


}
