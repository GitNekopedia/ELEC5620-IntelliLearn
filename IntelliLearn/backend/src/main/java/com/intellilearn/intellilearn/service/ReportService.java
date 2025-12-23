package com.intellilearn.intellilearn.service;
import com.intellilearn.intellilearn.model.Report;
import java.util.Date;

// ReportService.java
public interface ReportService {



    void generateReport(int stuId);


    Report getReportContentOfCurrentStudent(Integer stuId);
}