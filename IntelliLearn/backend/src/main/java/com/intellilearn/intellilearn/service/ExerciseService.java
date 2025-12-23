package com.intellilearn.intellilearn.service;

import com.intellilearn.intellilearn.model.Exercise;

public interface ExerciseService {

    void generateExerciseFromInformationForm(Integer stuId);
    Exercise getLatestExerciseByStuId(Integer stuId);
}