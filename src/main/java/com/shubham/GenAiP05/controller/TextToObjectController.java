package com.shubham.GenAiP05.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api")
public class TextToObjectController  {

    private final ChatClient chatClient;

    public TextToObjectController(ChatClient.Builder chatClientBuilder){

        this.chatClient = chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor()).build();
    }

    @GetMapping("/course")
    public CourseInfo extractCourseInfo(@RequestParam String msg){


        return chatClient
                .prompt()
                .user(msg)
                .options(ChatOptions.builder()
                        .temperature(0.4)
                        .model("gemini-2.5-flash-lite")
                        .maxTokens(1000)
                        .build())
                .call()
                .entity(CourseInfo.class);

    }

    @GetMapping("/courses")
    public List<CourseInfo> extractMultipleCoursesInfo(
            @RequestParam String topic,
            @RequestParam int count) {

        String prompt = String.format(
                "Generate %d courses on the topic '%s'. " +
                        "Return a JSON array where each object has these exact fields: " +
                        "title (String), level (String), durationInWeek (Integer), " +
                        "price (Integer), topics (List of Strings).",
                count, topic
        );

        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .entity(new ParameterizedTypeReference<List<CourseInfo>>() {});
    }

    public record CourseInfo(
            String title,
            String level,
            Integer durationInWeek,
            Integer price,
            List<String> topics

    ){}
}
