package com.SpringBoot.Campus_Service.controller;


import com.SpringBoot.Campus_Service.model.ChatResponse;
import com.SpringBoot.Campus_Service.service.AIService;
import com.SpringBoot.Campus_Service.model.ChatRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    @Autowired
    private AIService aiService;

    @PostMapping("/ask-question")
    public ChatResponse askQuestion(
            @RequestBody ChatRequest request
    ) {

        return aiService.askAI(
                request.getQuestion()
        );
    }
}