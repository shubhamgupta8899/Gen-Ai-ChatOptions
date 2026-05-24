package com.shubham.GenAiP05.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.DefaultChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CharOptionsController {

    private final ChatClient chatClient;

    public CharOptionsController(ChatClient chatClient){

        this.chatClient = chatClient;
    }

    @GetMapping("/default")
    public String askWithDefaultOptions(@RequestParam String query){

        return chatClient
                .prompt()
                .user(query)
                .call()
                .content();

    }

    @GetMapping("/ask")
    public ChatOptionsResponse askWithCustomOptions(@RequestParam String query){

        ChatOptions options = ChatOptions.builder()
                .model("gemini-2.5-flash-lite")
                .temperature(0.6)
                .maxTokens(100)
                .build();

        String ans =  chatClient
                .prompt()
                .user(query)
                .options(options)
                .call()
                .content();


        return new ChatOptionsResponse(query, ans, options.getModel(), options.getTemperature(), options.getMaxTokens());
    }

    public record ChatOptionsResponse(
            String question,
            String ans,
            String model,
            Double temp,
            Integer maxTokens
    ){}


}
