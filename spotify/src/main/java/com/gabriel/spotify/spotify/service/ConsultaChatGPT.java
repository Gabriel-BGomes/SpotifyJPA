package com.gabriel.spotify.spotify.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ConsultaChatGPT {

    private static ChatClient chatClient = null;

    public ConsultaChatGPT(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public static String obterInformacao(String texto) {
        return chatClient.prompt()
                .user("Faça a Biografia desse artista: " + texto)
                .call()
                .content();
    }

}
