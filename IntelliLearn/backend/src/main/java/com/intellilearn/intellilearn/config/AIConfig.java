package com.intellilearn.intellilearn.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {
    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.defaultSystem("You are a friendly chatbot responsible for acting as a teacher, " +
                        "advising students on how to study, and advising teachers on teaching")
                .build();
    }
}
