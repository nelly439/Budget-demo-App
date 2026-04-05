package com.budget.budgetdemoapp;

import com.budget.budgetdemoapp.data.model.repository.User;
import com.budget.budgetdemoapp.data.model.repository.UserRepository;
import com.budget.budgetdemoapp.services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Test
    void TestThatUserCanRegisterSuccessfully(){
        User user = new User("nelly","nebenezer86@gmail.com", "Dwaynerock1!!");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.register("nelly", "nebenezer86@gmail.com", "Dwaynerock1!!");

        assertNotNull(result);
        assertEquals("nelly", result.getName());
        assertEquals("nebenezer86@gmail.com", result.getEmail());
        assertEquals("Dwaynerock1!!", result.getPassword());
        verify(userRepository,times(1)).save(any(User.class));
    }

    @Test
    void shouldLoginSuccessfully() {
        User user = new User("nelly", "nebenezer86@gmail.com", "Dwaynerock1!!");
        when(userRepository.findByEmailAndPassword("nebenezer86@gmail.com", "Dwaynerock1!!")).thenReturn(Optional.of(user));

        User result = userService.login("nebenezer86@gmail.com", "Dwaynerock1!!");

        assertNotNull(result);
        assertEquals("nelly", result.getName());
        
    }

    }

