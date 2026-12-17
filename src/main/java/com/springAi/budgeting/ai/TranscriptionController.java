package com.springAi.budgeting.ai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class TranscriptionController {
    private final ChatClient chatClient;

    public TranscriptionController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping(value = "/trancribe", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("audio") MultipartFile file) {
        var resource = file.getResource();
        String contentType = file.getContentType();
        assert contentType != null;
        var type = MimeTypeUtils.parseMimeType(contentType);

        return chatClient.prompt()
                .user(u -> u.text("""
                        Transcreva fielmente este áudio em português brasileiro.
                                                  Responda apenas com a transcrição.
                        """).media(type,resource)).call().content();
    }
}
