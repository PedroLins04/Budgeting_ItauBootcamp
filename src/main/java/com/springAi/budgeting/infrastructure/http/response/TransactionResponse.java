package com.springAi.budgeting.infrastructure.http.response;

import com.springAi.budgeting.application.output.PersistTransactionOutput;

public record TransactionResponse(String id, String description, String category, double amount) {
    public static TransactionResponse from(PersistTransactionOutput persistTransactionOutput) {
        return new TransactionResponse(
                persistTransactionOutput.id(),
                persistTransactionOutput.category(),
                persistTransactionOutput.description(),
                persistTransactionOutput.value());
    }
}
