package com.example.quiz.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class AiConfig {

@Bean 
public ChatClient quizChatClient(ChatClient.Builder builder) {
     return builder
                .defaultOptions(
                    OllamaChatOptions.builder()
                        .model("qwen2.5:3b")
                        .format("json")
                        .temperature(0.2)
                )
                .build();

    }



}
