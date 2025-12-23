package com.intellilearn.intellilearn.controller;


import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.model.InformationForm;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.InformationFormService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class InformationFormController {

    @Autowired
    private InformationFormService informationFormService;

    @Autowired
    private JwtUtil jwtUtil;

    // 保存学生信息
    @PostMapping("/info")
    public Result saveStudentInfo(@RequestBody InformationForm studentInfo, HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");
            // 设置学生 ID
            studentInfo.setStuId(stuId);
            System.out.println("Student Info: " + studentInfo);

            // 保存学生信息
            informationFormService.saveStudentInfo(studentInfo);
            System.out.println("Student information saved successfully.");

            return Result.success("Student information saved successfully.");
        } catch (Exception e) {
            e.printStackTrace(); // 打印异常的完整堆栈跟踪
            return Result.error("Student information save failed.");
        }
    }

    // 通过当前学生查询最新的信息表
    @GetMapping("/info")
    public Result getStudentInfoByStuId(HttpServletRequest request) {
        // 从请求头中获取 JWT 令牌
        Integer stuId = (Integer) request.getAttribute("stuId");
        InformationForm studentInfo = informationFormService.getStudentInfoByStuId(stuId);
        if (studentInfo != null) {
            return Result.success(studentInfo);
        } else {
            return Result.error("Student information not found.");
        }
    }



}
