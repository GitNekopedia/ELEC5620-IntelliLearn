package com.intellilearn.intellilearn.controller;


import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.mapper.UserMapper;
import com.intellilearn.intellilearn.model.ClassSchedule;
import com.intellilearn.intellilearn.service.ClassScheduleService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/class-schedule")
public class ClassScheduleController {

    @Autowired
    private ClassScheduleService classScheduleService;
    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    private UserMapper userMapper;

    // 添加课程安排
    @PostMapping("/add")
    public ResponseEntity<String> addClassSchedule(@RequestBody ClassSchedule classSchedule) {
        try {
            classScheduleService.addClassSchedule(classSchedule);
            return ResponseEntity.ok("Class schedule added successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to add class schedule: " + e.getMessage());
        }
    }

    // 通过当前用户获取所有课程安排
    @GetMapping("/my-schedules")
    public ResponseEntity<List<ClassSchedule>> getClassSchedulesByStudent(HttpServletRequest request) {
        try {
            // 从请求头中获取 JWT 令牌
            Integer userId = (Integer) request.getAttribute("stuId");

            int roleById = userMapper.findRoleById(userId);
            List<ClassSchedule> classSchedules;
            if (roleById == 2) {
                // 获取学生的所有课程安排
                classSchedules = classScheduleService.getClassSchedulesByStuId(userId);
            } else if (roleById == 3) {
                // 获取老师的课表
                classSchedules = classScheduleService.getClassSchedulesByInstrId(userId);
            }  else {
                return ResponseEntity.status(401).body(null);
            }
            if (classSchedules != null && !classSchedules.isEmpty()) {
                return ResponseEntity.ok(classSchedules);
            } else {
                return ResponseEntity.status(404).body(null);
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }


}