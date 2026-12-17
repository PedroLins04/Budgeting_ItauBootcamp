package com.springAi.budgeting.ai;

import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TTSController {

    private final TextToSpeechModel textToSpeechModel;

    public TTSController(TextToSpeechModel textToSpeechModel) {
        this.textToSpeechModel = textToSpeechModel;
    }

    @PostMapping(value = "/synthesize", produces = "audio/wav")
    public ResponseEntity<ByteArrayResource> sinthesize(@RequestBody SynthesizeRequest request) {
        if (request.text() == null || request.text().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        byte[] audio = textToSpeechModel.call(request.text);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.inline()
                                .filename("audio.wav")
                                .build()
                                .toString())
                .contentLength(audio.length)
                .body(new ByteArrayResource(audio));
    }

    record SynthesizeRequest(String text) {
    }
}
