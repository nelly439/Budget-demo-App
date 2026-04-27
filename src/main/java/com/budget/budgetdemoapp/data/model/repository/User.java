package com.budget.budgetdemoapp.data.model.repository;

import lombok.Data;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Collection;

@Data
@RequiredArgsConstructor
@Document(collection = "user")


public class User {
    @Id
    private String userId;

    private String name;
    private String email;
    private String password;
    private String currency;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
}
