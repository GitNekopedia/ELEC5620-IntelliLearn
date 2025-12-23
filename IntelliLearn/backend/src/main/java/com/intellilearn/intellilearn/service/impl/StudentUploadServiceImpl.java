package com.intellilearn.intellilearn.service.impl;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.mapper.ExerciseMapper;
import com.intellilearn.intellilearn.mapper.StudentUploadMapper;
import com.intellilearn.intellilearn.model.Exercise;
import com.intellilearn.intellilearn.model.StudentUpload;
import com.intellilearn.intellilearn.service.StudentUploadService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class StudentUploadServiceImpl implements StudentUploadService {

    @Autowired
    private StudentUploadMapper studentUploadMapper;

    @Autowired
    private ExerciseMapper exerciseMapper;


    @Override
    public StudentUpload getLatestUploadByStuId(Integer stuId) {
        return studentUploadMapper.getLatestUploadByStuId(stuId);
    }



    @Override
    public void uploadStudentExercise(String studentAnswer, Integer stuId) {
        // 获取该学生的最新练习
        Exercise latestExercise = exerciseMapper.getLatestExerciseByStuId(stuId);
        if (latestExercise == null) {
            throw new RuntimeException("No exercise found for student ID: " + stuId);
        }


        // 创建 StudentUpload 对象并保存到数据库
        StudentUpload studentUpload = new StudentUpload();
        studentUpload.setExerciseId(latestExercise.getId());
        studentUpload.setStuId(stuId);
        studentUpload.setUploadTime(new Date());
        studentUpload.setContent(studentAnswer);

        studentUploadMapper.insertStudentUpload(studentUpload);
    }
}
