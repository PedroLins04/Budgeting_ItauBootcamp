package com.springAi.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GOOGLE_API_KEY", matches = ".+")
public class OpenAiChatModelIT {

    @Autowired
    OpenAiChatModel chatModel;

    @Test
    void should_receiveResponse_when_chatModelIsCalled() {

        String response = chatModel.call("Diga olá em uma frase curta.");
        assertThat(response).isNotBlank();
        System.out.println(response);
    }
}
