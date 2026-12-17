package com.springAi.budgeting.infrastructure.http;

import com.springAi.budgeting.ai.TranscriptionController;
import com.springAi.budgeting.application.ListTransactionByCategoryUseCase;
import com.springAi.budgeting.application.PersistTransactionUseCase;
import com.springAi.budgeting.domain.Category;
import com.springAi.budgeting.infrastructure.http.request.TransactionRequest;
import com.springAi.budgeting.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionByCategoryUseCase listTransactionByCategoryUseCase;
    private final TranscriptionController transcriptionController;
    private final ChatClient chatClient;
    private final TextToSpeechModel textToSpeechModel;

    public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
                                 ListTransactionByCategoryUseCase listTransactionByCategoryUseCase,
                                 TranscriptionController transcriptionController,
                                 ChatClient.Builder chatClientBuilder,
                                 @Value("classpath:prompts/system.st") Resource systemPrompts,
                                 TextToSpeechModel textToSpeechModel
    ) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionByCategoryUseCase = listTransactionByCategoryUseCase;
        this.transcriptionController = transcriptionController;
        this.chatClient = chatClientBuilder
                .defaultSystem(systemPrompts)
                .defaultTools(persistTransactionUseCase, listTransactionByCategoryUseCase)
                .build();
        this.textToSpeechModel = textToSpeechModel;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        var transaction = persistTransactionUseCase.execute(request.toInput());
        return TransactionResponse.from(transaction);
    }

    @GetMapping("/category")
    @ResponseStatus(HttpStatus.OK)
    public List<TransactionResponse> getTransactions(@RequestParam Category category) {
        return listTransactionByCategoryUseCase.executeList(category).stream()
                .map(TransactionResponse::from)
                .toList();
    }

    @PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = "audio/mp4")
    public ResponseEntity<ByteArrayResource> transcribe(@RequestParam("file") MultipartFile file) {
        var userMessage = transcriptionController.transcribe(file);

        var result = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();

        byte[] audio = textToSpeechModel.call(result);
        var resource = new ByteArrayResource(audio);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.inline()
                                .filename("audio.wav")
                                .build()
                                .toString())
                .contentLength(audio.length)
                .body(resource);
    }
}