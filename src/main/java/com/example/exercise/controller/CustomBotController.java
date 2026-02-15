package com.example.exercise.controller;

import com.example.exercise.model.ChatGPTRequest;
import com.example.exercise.model.ChatGPTResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/bot/chat")
public class CustomBotController {
    private static final Logger log = LoggerFactory.getLogger(CustomBotController.class);
    @Value("${spring.ai.openai.model}")
    private String model;

    @Value("${spring.ai.openai.url}")
    private String apiURL;

    @Autowired
    private RestTemplate template;

    @GetMapping("/analysisExercise")
    public String analysisExercise(@RequestParam(name = "prompt")String prompt){
        ChatGPTRequest request = new ChatGPTRequest(model, prompt);
        ChatGPTResponse chatGPTResponse =  template.postForObject(apiURL, request, ChatGPTResponse.class);
        log.info("prompt : {}", prompt);
        log.info("chatGPTResponse : {}", chatGPTResponse);
        return chatGPTResponse.getChoices().get(0).getMessage().getContent();
    }

    @GetMapping("/analysisDiet")
    public String analysisDiet(@RequestParam(name = "prompt")String prompt){
        ChatGPTRequest request = new ChatGPTRequest(model, prompt);
        ChatGPTResponse chatGPTResponse =  template.postForObject(apiURL, request, ChatGPTResponse.class);
        log.info("prompt : {}", prompt);
        log.info("chatGPTResponse : {}", chatGPTResponse);
        return chatGPTResponse.getChoices().get(0).getMessage().getContent();
    }

    @GetMapping("/analysisPersonInfo")
    public String analysisPersonInfo(@RequestParam(name = "prompt")String prompt){
        ChatGPTRequest request = new ChatGPTRequest(model, prompt);
        ChatGPTResponse chatGPTResponse =  template.postForObject(apiURL, request, ChatGPTResponse.class);
        log.info("prompt : {}", prompt);
        log.info("chatGPTResponse : {}", chatGPTResponse);
        return chatGPTResponse.getChoices().get(0).getMessage().getContent();
    }
}