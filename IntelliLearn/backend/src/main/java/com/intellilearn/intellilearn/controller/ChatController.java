package com.intellilearn.intellilearn.controller;


import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.AIService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author Yuqing Luo
 * @date 2024/10/8 22:10
 */

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    @Autowired
    private AIService aiService;

    private final ChatClient chatClient;

    ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // @GetMapping("/ask")
    // public Result<String> findPopularPlayers(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
    //     try {
    //
    //
    //         // Call ChatClient and get the response text
    //         String response = this.chatClient.prompt()
    //                 .user(message)
    //                 .call()
    //                 .content();
    //
    //         // Encapsulate the response in a Result object and return it
    //         return Result.success(response);
    //     } catch (Exception e) {
    //         // Handle possible exceptions and return an error Result object
    //         return Result.error("Error fetching AI response: " + e.getMessage());
    //     }
    // }

    @GetMapping("/ask")
    public Result<String> findPopularPlayers(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
        try {
            String response = aiService.generateTextByChatGpt(message);
            return Result.success(response);
        } catch (Exception e) {
            // Handle possible exceptions and return an error Result object
            return Result.error("Error fetching AI response: " + e.getMessage());
        }
    }
}
