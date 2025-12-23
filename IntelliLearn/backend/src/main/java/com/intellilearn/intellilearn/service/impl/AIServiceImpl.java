package com.intellilearn.intellilearn.service.impl;

import com.google.gson.JsonObject;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.AIService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AIServiceImpl implements AIService {
    private static final String API_KEY = "API_KEY";
    private static final String ENDPOINT_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-pro-latest:generateContent?key=" + API_KEY;

    private final ChatClient chatClient;

    AIServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String generateText(String userInput) {
        // 构建请求体
        JsonObject requestJson = new JsonObject();

        // 添加用户输入部分
        JsonObject userPart = new JsonObject();
        userPart.addProperty("text", userInput);

        JsonObject userContent = new JsonObject();
        userContent.addProperty("role", "user");
        userContent.add("parts", userPart);

        requestJson.add("contents", userContent);

        // 生成配置部分
        JsonObject generationConfig = new JsonObject();
        generationConfig.addProperty("temperature", 1);
        generationConfig.addProperty("topK", 5);
        // generationConfig.addProperty("topK", 0);
        generationConfig.addProperty("topP", 0.95);
        generationConfig.addProperty("maxOutputTokens", 8192);
        // generationConfig.addProperty("stopSequences", "");
        generationConfig.addProperty("stopSequences", "1");

        requestJson.add("generationConfig", generationConfig);

        // 安全配置部分
        JsonObject safetySettings = new JsonObject();
        safetySettings.addProperty("category", "HARM_CATEGORY_HARASSMENT");
        safetySettings.addProperty("threshold", "BLOCK_MEDIUM_AND_ABOVE");

        requestJson.add("safetySettings", safetySettings);

        // 使用RestTemplate发送HTTP请求
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");

        HttpEntity<String> requestEntity = new HttpEntity<>(requestJson.toString(), headers);

        // 发送POST请求并获取响应
        ResponseEntity<String> responseEntity = restTemplate.exchange(ENDPOINT_URL, HttpMethod.POST, requestEntity, String.class);

        return responseEntity.getBody();
    }

    @Override
    public String generateTextByChatGpt(String message) {
        // Call ChatClient and get the response text
        String response = this.chatClient.prompt()
                .user(message)
                .call()
                .content();

        // Encapsulate the response in a Result object and return it
        return response;
    }
}
