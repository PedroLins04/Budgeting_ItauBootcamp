package com.springAi.budgeting.infrastructure.repository;

import com.springAi.budgeting.domain.Category;
import com.springAi.budgeting.infrastructure.entity.TransactionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {
    List<TransactionEntity> findAllByCategory(Category category);
}
