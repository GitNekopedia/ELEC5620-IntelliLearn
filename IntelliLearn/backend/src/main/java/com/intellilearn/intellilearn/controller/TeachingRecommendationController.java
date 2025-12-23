// TeachingRecommendationController.java
package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.mapper.ApplicationMapper;
import com.intellilearn.intellilearn.mapper.ReportMapper;
import com.intellilearn.intellilearn.model.Report;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.model.TeachingRecommendation;
import com.intellilearn.intellilearn.service.TeachingRecommendationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api/teaching-recommendation")
public class TeachingRecommendationController {

    @Autowired
    private TeachingRecommendationService teachingRecommendationService;

    @Autowired
    ReportMapper reportMapper;


    @GetMapping("/content")
    public ResponseEntity<TeachingRecommendation> getRecommendationContent(@RequestParam int reportId) {
        TeachingRecommendation recommendationContent = teachingRecommendationService.getRecommendationContentByReportId(reportId);
        if (recommendationContent != null) {
            return ResponseEntity.ok(recommendationContent);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/generateTeachingRecommendation")
    public Result generateTeachingRecommendation(HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");

            int result = teachingRecommendationService.generateRecommendationFromReport(stuId);
            System.out.println("Insert result: " + result);
            if (result > 0) {
                return Result.success(result);
            } else {
                return Result.error("Teaching Recommendation insert failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("Teaching Recommendation insert failed");
        }
    }

    @GetMapping("/viewTeachingRecommendation")
    public Result viewTeachingRecommendation(@RequestParam int applicationId) {
        TeachingRecommendation teachingRecommendation = teachingRecommendationService.viewTeachingRecommendation(applicationId);
        return Result.success(teachingRecommendation.getRecommendationContent());

    }


}