package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.Application;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public interface ApplicationService {
    void addAnApplication(Integer stuId, LocalDateTime firstPreference, LocalDateTime secondPreference, LocalDateTime thirdPreference);
    Application getApplication(int teachingRecommendationId);

    List<Application> getApplicationList(Integer instructorId);

}
