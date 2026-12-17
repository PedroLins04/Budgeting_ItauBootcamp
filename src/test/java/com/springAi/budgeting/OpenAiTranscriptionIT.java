package com.springAi.budgeting;

import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeTypeUtils;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GOOGLE_API_KEY", matches = ".+")
public class OpenAiTranscriptionIT {

    @Autowired
    ChatClient.Builder builder;

    @ParameterizedTest
    @CsvSource({
            "Recording.m4a, shopping",
            "Recording2.m4a, mercado"
    })
    void should_containExpectedKeywords_when_audioFileAreProcessed(String fileName, String expectedKeyWord){
        var recording = new ClassPathResource("audios/" + fileName);

        String texto = builder.build().prompt()
                .user(u -> u
                        .text("""
                            Transcreva fielmente este áudio em português brasileiro.
                            Ele costuma conter um valor em reais, uma ação (gastei, paguei, comprei)
                            e um local ou estabelecimento.
                            Responda apenas com a transcrição.
                            """)
                        .media(MimeTypeUtils.parseMimeType("audio/mp4"), recording))
                .call()
                .content();


        System.out.println(texto);
        assertThat(texto).containsIgnoringCase(expectedKeyWord);
    }
}
