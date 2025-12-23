package com.intellilearn.intellilearn.service.impl;

import com.intellilearn.intellilearn.mapper.InformationFormMapper;
import com.intellilearn.intellilearn.model.InformationForm;
import com.intellilearn.intellilearn.service.InformationFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InformationFormServiceImpl implements InformationFormService {

    @Autowired
    private InformationFormMapper informationFormMapper;
    @Override
    public void saveStudentInfo(InformationForm studentInfo) {
        informationFormMapper.insertInformationForm(studentInfo);
    }

    @Override
    public InformationForm getStudentInfoByStuId(Integer stuId) {
        return informationFormMapper.getLatestInformationFormByStuId(stuId);
    }
}
