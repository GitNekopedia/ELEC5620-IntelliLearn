package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.StudentUpload;

public interface StudentUploadService {
    StudentUpload getLatestUploadByStuId(Integer stuId);
    void uploadStudentExercise(String studentAnswer, Integer stuId);
}
