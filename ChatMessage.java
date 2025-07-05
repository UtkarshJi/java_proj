package com.example.model_chatbot;

public class ChatMessage {
    private String sender;
    private String content;

    // No-arg constructor (required for JSON deserialization)
    public ChatMessage() {
    }

    // All-args constructor
    public ChatMessage(String sender, String content) {
        this.sender = sender;
        this.content = content;
    }

    // Getters and setters
    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}