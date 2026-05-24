package com.shubham.GenAiP05.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder){

        return chatClientBuilder
                .defaultSystem("""
                        You are the helpful spring ai tutor
                        answer clearly keep short
                        """)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }
}
