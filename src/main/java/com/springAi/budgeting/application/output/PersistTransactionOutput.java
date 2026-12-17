package com.springAi.budgeting.application.output;

import com.springAi.budgeting.domain.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record PersistTransactionOutput(String id, String description, String category, double value) {
    public static PersistTransactionOutput from(Transaction transaction) {
        return new PersistTransactionOutput(
                transaction.getId().uuid().toString(),
                transaction.getDescription()
                , transaction.getCategory().name()
                , BigDecimal.valueOf(transaction.getAmount()).setScale(2, RoundingMode.HALF_UP).doubleValue());
    }
}
