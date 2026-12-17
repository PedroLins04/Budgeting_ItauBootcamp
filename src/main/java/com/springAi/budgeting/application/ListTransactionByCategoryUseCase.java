package com.springAi.budgeting.application;

import com.springAi.budgeting.application.output.PersistTransactionOutput;
import com.springAi.budgeting.domain.Category;
import com.springAi.budgeting.infrastructure.repository.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTransactionByCategoryUseCase {
    private final TransactionRepository transactionRepository;

    public ListTransactionByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(description = "Lista transações por categoria")
    public List<PersistTransactionOutput> executeList(@ToolParam(description = "Categoria de uma transação") Category category) {
        return transactionRepository.findAllByCategory(category).stream().map(PersistTransactionOutput::from).toList();
    }
}
