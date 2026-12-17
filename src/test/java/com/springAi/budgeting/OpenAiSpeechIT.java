package com.springAi.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.google.genai.tts.GoogleGenAiTextToSpeechModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.Files;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GOOGLE_API_KEY", matches = ".+")
public class OpenAiSpeechIT {

    @Autowired
    GoogleGenAiTextToSpeechModel ttsModel;

    @Test
    void should_produce_audio_when_text_is_provided() throws IOException {
        var response = ttsModel.call("O valor total do serviço ficou em 80 reais. Posso confirmar o pagamento?");

        assertThat(response).isNotNull();
        assertThat(response).hasSizeGreaterThan(1024);

        var tempFile = Files.createTempFile("AUDIO", ".wav");
        Files.write(tempFile, response);

        System.out.println(tempFile.toAbsolutePath());
    }
}

