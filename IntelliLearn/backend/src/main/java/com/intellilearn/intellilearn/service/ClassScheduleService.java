package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.ClassSchedule;

import java.util.List;

public interface ClassScheduleService {
    void addClassSchedule(ClassSchedule classSchedule);
    List<ClassSchedule> getClassSchedulesByStuId(Integer stuId);
    List<ClassSchedule> getClassSchedulesByInstrId(Integer instrId);
}
