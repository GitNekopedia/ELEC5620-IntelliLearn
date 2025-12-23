package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.model.StudentUpload;
import com.intellilearn.intellilearn.service.StudentUploadService;
import io.jsonwebtoken.Jwt;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentUploadController {

    @Autowired
    private StudentUploadService studentUploadService;
    @Autowired
    JwtUtil jwtUtil;

    // 获取当前学生的最新上传
    @GetMapping("/latest-upload")
    public Result getLatestUpload(HttpServletRequest request) {
        try {
            // 从请求头中获取 JWT 令牌
            Integer stuId = (Integer) request.getAttribute("stuId");

            // 获取学生的最新上传
            StudentUpload latestUpload = studentUploadService.getLatestUploadByStuId(stuId);
            if (latestUpload != null) {
                return Result.success(latestUpload);
            } else {
                return Result.error("Your upload file is null");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 学生上传习题及答案
    @PostMapping("/upload-exercise")
    public Result uploadStudentExercise(@RequestParam String studentAnswer, HttpServletRequest request) {
        // 从请求头中获取 JWT 令牌并提取学生 ID
        Integer stuId = (Integer) request.getAttribute("stuId");
        try {
            studentUploadService.uploadStudentExercise(studentAnswer, stuId);
            return Result.success("Submit successfully");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}