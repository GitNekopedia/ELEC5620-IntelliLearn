package com.intellilearn.intellilearn.service.impl;

import com.google.gson.JsonObject;
import com.intellilearn.intellilearn.mapper.ExerciseMapper;
import com.intellilearn.intellilearn.mapper.InformationFormMapper;
import com.intellilearn.intellilearn.mapper.SubjectMapper;
import com.intellilearn.intellilearn.model.Exercise;
import com.intellilearn.intellilearn.model.InformationForm;
import com.intellilearn.intellilearn.model.UserInputRequest;
import com.intellilearn.intellilearn.service.AIService;
import com.intellilearn.intellilearn.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class ExerciseServiceImpl implements ExerciseService {

    @Autowired
    private ExerciseMapper exerciseMapper;

    @Autowired
    private InformationFormMapper informationFormMapper;

    @Autowired
    private AIService aiService;

    @Autowired
    private SubjectMapper subjectMapper;



    // version 1: using gemini
    // @Override
    // public void generateExerciseFromInformationForm(Integer stuId) {
    //     // 通过 stuId 获取学生最新的一张信息表
    //     InformationForm informationForm = informationFormMapper.getLatestInformationFormByStuId(stuId);
    //
    //     if (informationForm == null) {
    //         throw new RuntimeException("No information form found for student ID: " + stuId);
    //     }
    //
    //     String subject = subjectMapper.getSubjectNameBySubjectId(informationForm.getSubjectId());
    //     String grade = informationForm.getGrade();
    //     String goal = informationForm.getGoal();
    //
    //
    //     // 根据学生信息生成练习内容（使用 AI 服务）
    //     String userInput = String.format(
    //             "根据以下信息，出三个对应科目的题目测试一下这个学生的水平。 学生信息: Subject: %s,\nGrade: %s,\nGoal: %s. 只需以这样的格式给出三个问题 \"Question1:...Question2:...Question3:...\",用英文回答。",
    //             subject, grade, goal
    //     );
    //
    //     String generatedExerciseContent = aiService.generateText(userInput);
    //
    //     // 保存生成的练习
    //     Exercise exercise = new Exercise();
    //     exercise.setStuId(stuId);
    //     exercise.setContent(generatedExerciseContent);
    //     exercise.setInformationFormId(informationForm.getId());
    //     exercise.setAssignedTime(LocalDateTime.now());
    //     exercise.setStatus(0); // 初始状态为未完成
    //
    //     exerciseMapper.insertExercise(exercise);
    // }

    // version 2: using chatGPT
    @Override
    public void generateExerciseFromInformationForm(Integer stuId) {
        // 通过 stuId 获取学生最新的一张信息表
        InformationForm informationForm = informationFormMapper.getLatestInformationFormByStuId(stuId);

        if (informationForm == null) {
            throw new RuntimeException("No information form found for student ID: " + stuId);
        }

        String subject = subjectMapper.getSubjectNameBySubjectId(informationForm.getSubjectId());
        String grade = informationForm.getGrade();
        String goal = informationForm.getGoal();
        String email = informationForm.getEmail();
        String additionalNotes = informationForm.getAdditionalNotes();


        // 根据学生信息生成练习内容（使用 AI 服务）
        String userInput = String.format(
                "根据以下信息，出三个对应科目的题目测试一下这个学生的水平。 学生信息: Subject: %s,\nGrade: %s,\nGoal: %s. 只需以这样的格式给出三个问题 \"Question1:...Question2:...Question3:...\",保留学生的邮箱，%s,和additionalNotes,%s用英文回答。",
                subject, grade, goal, email, additionalNotes
        );

        String generatedExerciseContent = aiService.generateTextByChatGpt(userInput);

        // 保存生成的练习
        Exercise exercise = new Exercise();
        exercise.setStuId(stuId);
        exercise.setContent(generatedExerciseContent);
        exercise.setInformationFormId(informationForm.getId());
        exercise.setAssignedTime(LocalDateTime.now());
        exercise.setStatus(0); // 初始状态为未完成

        exerciseMapper.insertExercise(exercise);
    }

    @Override
    public Exercise getLatestExerciseByStuId(Integer stuId) {
        return exerciseMapper.getLatestExerciseByStuId(stuId);
    }

}