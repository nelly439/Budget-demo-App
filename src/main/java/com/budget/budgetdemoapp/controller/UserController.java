package com.budget.budgetdemoapp.controller;

import com.budget.budgetdemoapp.data.model.repository.Session;
import com.budget.budgetdemoapp.data.model.repository.User;
import com.budget.budgetdemoapp.services.SessionService;
import com.budget.budgetdemoapp.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final SessionService sessionService;

    @PostMapping("/register")
    public User register(@RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password) {
        return userService.register(name, email, password);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String email,
                                     @RequestParam String password) {
        User user = userService.login(email, password);
        Session session = sessionService.createSession(user.getUserId());
        Map<String, String> response = new HashMap<>();
        response.put("sessionToken", session.getSessionToken());
        response.put("userId", user.getUserId());
        return response;

    }

    @PostMapping("/logout")
    public void logout(@RequestParam String sessionToken) {
        sessionService.deleteSession(sessionToken);
    }

}