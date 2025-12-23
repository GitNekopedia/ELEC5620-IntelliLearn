package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.ClassSchedule;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface ClassScheduleMapper {

    @Insert("INSERT INTO class_schedule (stu_id, instr_id, subject_id, time, end_time, create_time) " + "VALUES (#{stuId}, #{instrId}, #{subjectId}, #{time}, #{endTime}, #{createTime})")
    void insertClassSchedule(ClassSchedule classSchedule);

    @Select("SELECT * FROM class_schedule WHERE stu_id = #{stuId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "instrId", column = "instr_id"),
            @Result(property = "subjectId", column = "subject_id"),
            @Result(property = "time", column = "time"),
            @Result(property = "endTime", column = "end_time"),
            @Result(property = "createTime", column = "create_time")
    })    List<ClassSchedule> getClassSchedulesByStuId(Integer stuId);

    @Select("SELECT * FROM class_schedule WHERE instr_id = #{userId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "instrId", column = "instr_id"),
            @Result(property = "subjectId", column = "subject_id"),
            @Result(property = "time", column = "time"),
            @Result(property = "endTime", column = "end_time"),
            @Result(property = "createTime", column = "create_time")
    })
    List<ClassSchedule> getClassSchedulesByInstrId(Integer userId);
}

