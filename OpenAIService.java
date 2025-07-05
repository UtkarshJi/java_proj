package com.example.model_chatbot;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OpenAIService {

    @Autowired
    private ChatModel chatModel;

    public String getChatbotResponse(String fullContextPrompt) {
        try {
            PromptTemplate promptTemplate = new PromptTemplate("""
            The following is a conversation between a user and an AI assistant.
            Continue the conversation accordingly.

            {history}
            """);
            promptTemplate.add("history", fullContextPrompt);
            Prompt prompt = promptTemplate.create();

            return chatModel.call(prompt).getResult().getOutput().getText();
        } catch (Exception e) {
            return "Sorry, I encountered an error: " + e.getMessage();
        }
    }
}