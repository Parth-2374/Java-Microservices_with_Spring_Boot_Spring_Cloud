package com.SpringBoot.Campus_Service.service;

import com.SpringBoot.Campus_Service.model.ChatResponse;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public ChatResponse askAI(String question) {

        return new ChatResponse(
                "AI Response for : " + question,
                "success"
        );
    }
}