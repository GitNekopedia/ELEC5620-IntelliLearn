package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.Application;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ApplicationMapper {

    @Insert("INSERT INTO application (stu_id, first_preference, second_preference, third_preference, status_id) " +
            "values (#{stuId}, #{firstPreference}, #{secondPreference}, #{thirdPreference}, #{status})")
    void addAnApplication(Application application);

    @Select("SELECT * FROM application left join teaching_recommendation on id=teaching_recommendation.application_id "+
    "where teaching_recommendation.id=#{teachingRecommendationId}")
    Application getAnApplication(int teachingRecommendationId);

    @Select("SELECT * from application where stu_id = #{stuId} order by id desc limit 1")
    Application getStuLatestApplication(int stuId);


    @Update("UPDATE application set instr_id = #{instrId} where id = #{applicationId}")
    void updateInstrId(int applicationId, int instrId);

    @Select("SELECT * from application where instr_id = #{instructorId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "instrId", column = "instr_id"),
            @Result(property = "firstPreference", column = "first_preference"),
            @Result(property = "secondPreference", column = "second_preference"),
            @Result(property = "thirdPreference", column = "third_preference"),
            @Result(property = "status", column = "status_id")
    })
    List<Application> getApplicationList(Integer instructorId);


    @Update("UPDATE application set status_id = 1 where id = #{applicationId}")
    void approveApplication(int applicationId);

    @Update("UPDATE application set status_id = 2 where id = #{applicationId}")
    void rejectApplication(int applicationId);
}
