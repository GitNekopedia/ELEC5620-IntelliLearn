package com.intellilearn.intellilearn.service.impl;


import com.intellilearn.intellilearn.mapper.ApplicationMapper;
import com.intellilearn.intellilearn.model.Application;
import com.intellilearn.intellilearn.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    ApplicationMapper applicationMapper;

    @Override
    public void addAnApplication(Integer stuId, LocalDateTime firstPreference, LocalDateTime secondPreference, LocalDateTime thirdPreference) {
        Application application = new Application();
        application.setFirstPreference(firstPreference);
        application.setSecondPreference(secondPreference);
        application.setThirdPreference(thirdPreference);
        application.setStuId(stuId);
        application.setStatus(0);
        applicationMapper.addAnApplication(application);

    }

    @Override
    public Application getApplication(int teachingRecommendationId) {
        return applicationMapper.getAnApplication(teachingRecommendationId);
    }

    @Override
    public List<Application> getApplicationList(Integer instructorId) {
        return applicationMapper.getApplicationList(instructorId);
    }
}
