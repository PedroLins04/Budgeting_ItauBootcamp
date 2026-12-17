package com.springAi.budgeting.infrastructure.repository;

import com.springAi.budgeting.domain.Category;
import com.springAi.budgeting.domain.Transaction;

import java.util.List;

public interface TransactionRepository {
    Transaction save(Transaction transaction);

    List<Transaction> findAllByCategory(Category category);
}
