package com.SpringBoot.Campus_Service.model;


public class ChatResponse {

    private String answer;
    private String status;

    public ChatResponse() {
    }

    public ChatResponse(String answer, String status) {
        this.answer = answer;
        this.status = status;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}