package com.budget.budgetdemoapp.data.model.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
    List<Category> findByBudgetId(String budgetId);
    List<Category> findByUserId(String userId);
}
