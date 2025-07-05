package com.example.model_chatbot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AIController {

    @Autowired
    private OpenAIService openAIService;

    // Maintain a chat history per user (e.g., by username)
    private final Map<String, List<ChatMessage>> userHistories = new HashMap<>();

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public ChatMessage handleChatMessage(ChatMessage message) {
        String sender = message.getSender();

        userHistories.putIfAbsent(sender, new ArrayList<>());
        List<ChatMessage> history = userHistories.get(sender);
        history.add(message);

        StringBuilder contextBuilder = new StringBuilder();
        for (ChatMessage msg : history) {
            contextBuilder.append(msg.getSender()).append(": ").append(msg.getContent()).append("\n");
        }
        contextBuilder.append("Chatbot: ");

        String response = openAIService.getChatbotResponse(contextBuilder.toString());

        ChatMessage botMessage = new ChatMessage("Chatbot", response);
        history.add(botMessage);

        return botMessage;
    }
}
