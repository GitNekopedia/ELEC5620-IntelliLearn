package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.Exercise;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ExerciseMapper {

    @Insert("INSERT INTO Exercise (stu_id, information_form_id, content, assigned_time, status) " +
            "VALUES (#{stuId}, #{informationFormId}, #{content}, #{assignedTime}, #{status})")
    void insertExercise(Exercise exercise);

    // 获取某个信息表对应的练习
    @Select("SELECT * FROM Exercise WHERE information_form_id = #{informationFormId}")
    Exercise getExerciseByInformationFormId(Integer informationFormId);

    // 获取某个学生的最新练习
    @Select("SELECT * FROM Exercise WHERE stu_id = #{stuId} ORDER BY assigned_time DESC LIMIT 1")
    Exercise getLatestExerciseByStuId(Integer stuId);
}