package com.budget.budgetdemoapp.data.model.repository;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "sessions")
public class Session {
        @Id
        private String id;

        private String userId;
        private String sessionToken;
        private LocalDateTime createdAt;
        private LocalDateTime expiresAt;
    }

