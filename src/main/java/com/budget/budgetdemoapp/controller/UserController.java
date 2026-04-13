package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.User;
import com.budget.budgetdemoapp.data.model.repository.UserRepository;
import com.budget.budgetdemoapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public User createUser(@RequestParam String email, @RequestParam String password) {

        return userService.login(email,  password);
    }

}
