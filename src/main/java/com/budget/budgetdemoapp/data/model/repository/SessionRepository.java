package com.budget.budgetdemoapp.data.model.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface SessionRepository extends MongoRepository<Session, String> {
        Optional<Session> findBySessionToken(String sessionToken);
        void deleteBySessionToken(String sessionToken);
    }

