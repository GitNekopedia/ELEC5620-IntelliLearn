package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.dto.ApplicationDTO;
import com.intellilearn.intellilearn.mapper.ApplicationMapper;
import com.intellilearn.intellilearn.model.Application;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.ApplicationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private ApplicationMapper applicationMapper;

    @PostMapping("/apply")
    public Result apply(@RequestBody ApplicationDTO applicationDTO, HttpServletRequest request) {
        System.out.println("Received applicationDTO: " + applicationDTO);
        LocalDateTime firstPreference = applicationDTO.getFirstPreference();
        LocalDateTime secondPreference = applicationDTO.getSecondPreference();
        LocalDateTime thirdPreference = applicationDTO.getThirdPreference();
        Integer stuId = (Integer) request.getAttribute("stuId");
        if (firstPreference == null || secondPreference == null || thirdPreference == null) {
            ResponseEntity.badRequest().body("Preferences cannot be null or empty");
        }
        applicationService.addAnApplication(stuId, firstPreference, secondPreference, thirdPreference);
        return Result.success();
    }

    @GetMapping("/info")
    public Result info(int teacherRecommendationId) {
        try{
            Application application = applicationService.getApplication(teacherRecommendationId);
            return Result.success(application);
        }catch (Exception e) {
            e.printStackTrace();
            return Result.error("something went wrong");
        }
    }

    @GetMapping("/checkApplication")
    public Result getInstructorsApplicationList(HttpServletRequest request) {
        Integer instructorId = (Integer) request.getAttribute("stuId");
        List<Application> applicationList = applicationService.getApplicationList(instructorId);
        return Result.success(applicationList);
    }

    @PutMapping("/approveApplication")
    public Result approveApplication(@RequestBody Map<String, Integer> request) {
        Integer applicationId = request.get("applicationId");
        if (applicationId != null) {

            // 执行批准操作
            applicationMapper.approveApplication(applicationId);
            return Result.success("Application approved");
        } else {
            return Result.error("applicationId is null");
        }
    }

    @PutMapping("/rejectApplication")
    public Result rejectApplication(@RequestBody Map<String, Integer> request) {
        Integer applicationId = request.get("applicationId");
        System.out.println(applicationId);
        if (applicationId != null) {
            // 执行拒绝操作
            System.out.println("reject application");
            applicationMapper.rejectApplication(applicationId);
            return Result.success("Application rejected");
        } else {
            return Result.error("Missing applicationId");
        }
    }

}
