package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.InformationForm;

public interface InformationFormService {

    // 保存学生信息
    public void saveStudentInfo(InformationForm studentInfo);

    // 通过学生ID查询信息
    public InformationForm getStudentInfoByStuId(Integer stuId);



}
