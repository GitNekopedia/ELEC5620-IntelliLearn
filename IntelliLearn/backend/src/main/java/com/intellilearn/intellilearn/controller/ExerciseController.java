package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.model.Exercise;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.ExerciseService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class ExerciseController {

    @Autowired
    private ExerciseService exerciseService;
    @Autowired
    JwtUtil jwtUtil;

    // 基于学生的最新信息表生成练习
    @PostMapping("/generate-exercise")
    public Result generateExerciseFromLatestInformationForm(HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");
            // 生成练习
            exerciseService.generateExerciseFromInformationForm(stuId);

            return Result.success("Exercise generated and saved successfully.");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 获取当前学生的最新练习
    @GetMapping("/latest-exercise")
    public Result getLatestExerciseByStuId(HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");
            System.out.println("Extracted Student ID: " + stuId); // 打印学生 ID
            Exercise exercise = exerciseService.getLatestExerciseByStuId(stuId);
            if (exercise != null) {
                return Result.success(exercise);
            } else {
                return Result.error("Exercise not found.");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}