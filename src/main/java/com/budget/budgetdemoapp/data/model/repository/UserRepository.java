package com.budget.budgetdemoapp.data.model.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends MongoRepository<User, Long> {

    boolean existsByName(String name);
    Optional<User> findByEmailAndPassword(String email, String password);
    
}
