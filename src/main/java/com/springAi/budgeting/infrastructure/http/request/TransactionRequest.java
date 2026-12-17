package com.springAi.budgeting.infrastructure.http.request;

import com.springAi.budgeting.application.input.PersistTransactionInput;
import com.springAi.budgeting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
