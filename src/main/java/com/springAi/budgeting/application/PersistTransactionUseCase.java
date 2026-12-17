package com.springAi.budgeting.application;

import com.springAi.budgeting.application.input.PersistTransactionInput;
import com.springAi.budgeting.application.output.PersistTransactionOutput;
import com.springAi.budgeting.domain.Transaction;
import com.springAi.budgeting.infrastructure.repository.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(description = "Persiste uma nova transação")
    public PersistTransactionOutput execute(@ToolParam(description = "input para criação") PersistTransactionInput input) {
        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));

        return PersistTransactionOutput.from(transaction);
    }
}
