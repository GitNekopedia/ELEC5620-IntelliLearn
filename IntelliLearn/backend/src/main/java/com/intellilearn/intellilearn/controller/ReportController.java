package com.intellilearn.intellilearn.controller;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.model.Report;
import com.intellilearn.intellilearn.model.Result;
import com.intellilearn.intellilearn.service.ReportService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// ReportController.java
@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private JwtUtil jwtUtil;

    // Endpoint to insert a new report
    @PostMapping("/insert")
    public Result generateReportFromUpload(HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");
            reportService.generateReport(stuId);
            return Result.success("Report generated successfully");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/content")
    public Result getReportContent(HttpServletRequest request) {
        try {
            Integer stuId = (Integer) request.getAttribute("stuId");
            System.out.println(stuId);
            Report reportContent = reportService.getReportContentOfCurrentStudent(stuId);
            return Result.success(reportContent);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}


