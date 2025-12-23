package com.intellilearn.intellilearn.service.impl;// ReportServiceImpl.java
import com.intellilearn.intellilearn.mapper.ReportMapper;
import com.intellilearn.intellilearn.mapper.StudentUploadMapper;
import com.intellilearn.intellilearn.model.Report;
import com.intellilearn.intellilearn.model.StudentUpload;
import com.intellilearn.intellilearn.service.AIService;
import com.intellilearn.intellilearn.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportMapper reportMapper;
    @Autowired
    private StudentUploadMapper studentUploadMapper;
    @Autowired
    private AIService aiService;



    // version1: use gemini ai
    // @Override
    // public void generateReport(int stuId) {
    //
    //
    //
    //     StudentUpload studentUpload = studentUploadMapper.getLatestUploadByStuId(stuId);
    //     if (studentUpload == null) {
    //         throw new RuntimeException("No upload found!");
    //     }
    //
    //     String generatedExerciseContent = aiService.generateText("根据这份测试的问题以及答案，出一份学习报告，内容包括问题的对错，学生的弱点和长处，学习的建议" + studentUpload.getContent() + "用英文回答");
    //     Report report = new Report();
    //     report.setUploadId(studentUpload.getId());
    //     report.setReportTime(LocalDateTime.now());
    //     report.setReportContent(generatedExerciseContent);
    //     reportMapper.insertReport(report);
    // }


    // version2: user chatgpt
    public void generateReport(int stuId) {

        System.out.println("using this method");

        StudentUpload studentUpload = studentUploadMapper.getLatestUploadByStuId(stuId);
        if (studentUpload == null) {
            throw new RuntimeException("No upload found!");
        }


        String generatedExerciseContent = aiService.generateTextByChatGpt("根据这份测试的问题以及答案，出一份学习报告，内容包括问题的对错，学生的弱点和长处，学习的建议。保留学生的邮箱和additionalNotes," + studentUpload.getContent() + "用英文回答");
        System.out.println(generatedExerciseContent);
        Report report = new Report();
        report.setUploadId(studentUpload.getId());
        report.setReportTime(LocalDateTime.now());
        report.setReportContent(generatedExerciseContent);
        reportMapper.insertReport(report);
    }
    @Override
    public Report getReportContentOfCurrentStudent(Integer stuId) {
        return reportMapper.getReportByStuId(stuId);
    }



}