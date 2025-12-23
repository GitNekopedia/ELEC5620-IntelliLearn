// TeachingRecommendationService.java
package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.TeachingRecommendation;

import java.util.Date;

public interface TeachingRecommendationService {
    TeachingRecommendation getRecommendationContentByReportId(int reportId);
    int generateRecommendationFromReport(int stuId);

    TeachingRecommendation viewTeachingRecommendation(int applicationId);
}