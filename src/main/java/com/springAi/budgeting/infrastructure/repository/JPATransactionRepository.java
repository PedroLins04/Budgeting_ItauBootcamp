package com.springAi.budgeting.infrastructure.repository;

import com.springAi.budgeting.domain.Category;
import com.springAi.budgeting.domain.Transaction;
import com.springAi.budgeting.infrastructure.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

import static java.util.Arrays.stream;

@Repository
public class JPATransactionRepository implements TransactionRepository {

    private final TransactionEntityRepository transactionEntityRepository;

    public JPATransactionRepository(TransactionEntityRepository transactionEntityRepository) {
        this.transactionEntityRepository = transactionEntityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);
        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionEntityRepository.findAllByCategory(category)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
