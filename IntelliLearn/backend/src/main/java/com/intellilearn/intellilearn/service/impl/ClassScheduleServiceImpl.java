package com.intellilearn.intellilearn.service.impl;

import com.intellilearn.intellilearn.mapper.ClassScheduleMapper;
import com.intellilearn.intellilearn.model.ClassSchedule;
import com.intellilearn.intellilearn.service.ClassScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ClassScheduleServiceImpl implements ClassScheduleService {


    @Autowired
    ClassScheduleMapper classScheduleMapper;

    @Override
    public void addClassSchedule(ClassSchedule classSchedule) {
        classSchedule.setCreateTime(new Date());
        classScheduleMapper.insertClassSchedule(classSchedule);
    }

    @Override
    public List<ClassSchedule> getClassSchedulesByStuId(Integer stuId) {
        return classScheduleMapper.getClassSchedulesByStuId(stuId);
    }

    @Override
    public List<ClassSchedule> getClassSchedulesByInstrId(Integer instrId) {
        return classScheduleMapper.getClassSchedulesByInstrId(instrId);
    }

}
