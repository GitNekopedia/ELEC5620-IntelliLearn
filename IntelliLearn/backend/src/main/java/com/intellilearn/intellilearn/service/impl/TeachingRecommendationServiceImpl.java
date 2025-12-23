// TeachingRecommendationServiceImpl.java
package com.intellilearn.intellilearn.service.impl;

import com.intellilearn.intellilearn.mapper.ApplicationMapper;
import com.intellilearn.intellilearn.mapper.ReportMapper;
import com.intellilearn.intellilearn.mapper.TeachingRecommendationMapper;
import com.intellilearn.intellilearn.model.Application;
import com.intellilearn.intellilearn.model.Report;
import com.intellilearn.intellilearn.model.TeachingRecommendation;
import com.intellilearn.intellilearn.service.AIService;
import com.intellilearn.intellilearn.service.TeachingRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
public class TeachingRecommendationServiceImpl implements TeachingRecommendationService {

    @Autowired
    private TeachingRecommendationMapper teachingRecommendationMapper;
    @Autowired
    private ReportMapper reportMapper;
    @Autowired
    private ApplicationMapper applicationMapper;
    @Autowired
    private AIService aiService;

    @Override
    public TeachingRecommendation getRecommendationContentByReportId(int reportId) {
        return teachingRecommendationMapper.getRecommendationContentByReportId(reportId);
    }

    @Override
    public int generateRecommendationFromReport(int stuId) {
        Report reportByStuId = reportMapper.getReportByStuId(stuId);
        Integer reportId = reportByStuId.getId();
        Report report = reportMapper.getReportById(reportId);
        if (report == null) {
            throw new RuntimeException("No information form found for report ID: " + reportId);
        }

        System.out.println("reportId:" + report.getId());
        String reportContent = report.getReportContent();
        System.out.println("reportContent:" + reportContent);

        String message = "下面是一份学生做了测试题之后生成的报告，根据报告的内容，生成一份教学建议，这份教学建议将发送给对应科目的老师。报告的内容如下："+report.getReportContent()+"只需直接回答教学建议，在教学建议前面附上报告内容中的做题部分在末尾保留学生的邮箱和additionalNotes,。用英文回答";
        String generatedExerciseContent = aiService.generateTextByChatGpt(message);
        int instrId= teachingRecommendationMapper.selectRandomInstrId(reportId);
        Application stuLatestApplication = applicationMapper.getStuLatestApplication(stuId);
        int applicationId = stuLatestApplication.getId();

        TeachingRecommendation teachingRecommendation = new TeachingRecommendation();
        teachingRecommendation.setApplicationId(applicationId);
        teachingRecommendation.setReportId(reportId);
        teachingRecommendation.setRecommendationContent(generatedExerciseContent);
        teachingRecommendation.setInstrId(instrId);
        teachingRecommendation.setCreateTime(LocalDateTime.now());

        // 修改application的instruId
        applicationMapper.updateInstrId(applicationId, instrId);

        return teachingRecommendationMapper.insertTeachingRecommendation(teachingRecommendation);
    }

    @Override
    public TeachingRecommendation viewTeachingRecommendation(int applicationId) {
        return teachingRecommendationMapper.checkTeachingRecommendation(applicationId);
    }


}