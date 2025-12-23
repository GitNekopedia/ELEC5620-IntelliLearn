package com.intellilearn.intellilearn.controller;

import com.google.gson.JsonObject;

import com.intellilearn.intellilearn.model.UserInputRequest;
import com.intellilearn.intellilearn.service.AIService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 * @author Yuqing Luo
 * @date 2024/10/20 20:48
 */
@RestController()
@RequestMapping("/api/ai")
@Slf4j
public class GeminiApiController {
    // 替换为你的Gemini API密钥和API UR
    private static final String API_KEY = "AIzaSyCiqJ8V-M0O_Jo9MW0bd893MYGYRatJwBE";
    private static final String ENDPOINT_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-pro-latest:generateContent?key=" + API_KEY;

    @Autowired
    AIService aiService;

    @PostMapping("/generateText")
    public String generateText(@RequestBody UserInputRequest userInput) {

        return(aiService.generateText(userInput.getUserInput()));

    }

    // }    @PostMapping("/generateText")
    // public String generateText(@RequestBody UserInputRequest userInput) {
    //
    //     // 构建请求体
    //     JsonObject requestJson = new JsonObject();
    //
    //     // 添加用户输入部分
    //     JsonObject userPart = new JsonObject();
    //     userPart.addProperty("text", userInput.getUserInput());
    //
    //     JsonObject userContent = new JsonObject();
    //     userContent.addProperty("role", "user");
    //     userContent.add("parts", userPart);
    //
    //     requestJson.add("contents", userContent);
    //
    //     // 生成配置部分
    //     JsonObject generationConfig = new JsonObject();
    //     generationConfig.addProperty("temperature", 1);
    //     generationConfig.addProperty("topK", 0);
    //     generationConfig.addProperty("topP", 0.95);
    //     generationConfig.addProperty("maxOutputTokens", 8192);
    //     generationConfig.addProperty("stopSequences", "");
    //
    //     requestJson.add("generationConfig", generationConfig);
    //
    //     // 安全配置部分
    //     JsonObject safetySettings = new JsonObject();
    //     safetySettings.addProperty("category", "HARM_CATEGORY_HARASSMENT");
    //     safetySettings.addProperty("threshold", "BLOCK_MEDIUM_AND_ABOVE");
    //
    //     requestJson.add("safetySettings", safetySettings);
    //
    //     // 使用RestTemplate发送HTTP请求
    //     RestTemplate restTemplate = new RestTemplate();
    //     HttpHeaders headers = new HttpHeaders();
    //     headers.add("Content-Type", "application/json");
    //
    //     HttpEntity<String> requestEntity = new HttpEntity<>(requestJson.toString(), headers);
    //
    //     // 发送POST请求并获取响应
    //     ResponseEntity<String> responseEntity = restTemplate.exchange(
    //             ENDPOINT_URL,
    //             HttpMethod.POST,
    //             requestEntity,
    //             String.class
    //     );
    //
    //     return responseEntity.getBody();
    // }
}
