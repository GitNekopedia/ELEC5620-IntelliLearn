package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.mapper.SubjectMapper;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.model.User;
import com.intellilearn.intellilearn.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;
    @Autowired
    private SubjectMapper subjectMapper;

    @PostMapping("/register/student")
    public Result registerStudent(@RequestParam String username, @RequestParam String password) {
        int result = userService.registerStu(username, password);
        if (result == -1) {
            return Result.error("User already exists");
        } else {
            return Result.success("User registered successfully");
        }
    }

    @PostMapping("/register/instructor")
    public Result registerTeacher(@RequestParam String username, @RequestParam String password, @RequestParam Integer subject) {
        log.info("subject: {}", subject);
        int result = userService.registerIns(username, password, subject);
        if (result == -1) {
            return Result.error("User already exists");
        } else {
            return Result.success("User registered successfully");
        }
    }

    // @PostMapping("/login")
    // public String login(@RequestParam String username, @RequestParam String password) {
    //     String token = userService.login(username, password);
    //     if (token == null) {
    //         return "Login failed: invalid username or password";
    //     } else {
    //         return "Login successful! Token: " + token;
    //     }
    // }

    @PostMapping("/login/instructor")
    public Result instructorLogin(@RequestParam String username, @RequestParam String password) {
        ResponseEntity<String> loginResponse = userService.login(username, password);
        // 检查登录的响应状态
        if (loginResponse.getStatusCode() == HttpStatus.UNAUTHORIZED) {
            return Result.error("Invalid username or password");
        }
        // 获取登录成功后的 JWT 令牌
        String token = loginResponse.getBody();
        // 将 JWT 令牌返回给客户端
        return Result.success(token);
    }

    @PostMapping("/login/student")
    public Result studentLogin(@RequestParam String username, @RequestParam String password) {
        ResponseEntity<String> loginResponse = userService.login(username, password);
        // 检查登录的响应状态
        if (loginResponse.getStatusCode() == HttpStatus.UNAUTHORIZED) {
            return Result.error("Invalid username or password");
        }
        // 获取登录成功后的 JWT 令牌
        String token = loginResponse.getBody();
        // 将 JWT 令牌返回给客户端
        return Result.success(token);
    }

    @GetMapping("/Subject")
    public Result getSubject() {
        return Result.success(subjectMapper.getSubjects());
    }

}
