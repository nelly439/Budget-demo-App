package com.budget.budgetdemoapp.data.model.repository;

import lombok.Data;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@RequiredArgsConstructor

public class User {
    @Id
    @Generated
    private String userId;

    private String name;
    private String email;
    private String password;
    private String currency;
    boolean createdAt;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
}
