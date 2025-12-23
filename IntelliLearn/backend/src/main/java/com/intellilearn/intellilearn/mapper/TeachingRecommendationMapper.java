// TeachingRecommendationMapper.java
package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.TeachingRecommendation;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface TeachingRecommendationMapper {
    @Select("SELECT * FROM teaching_recommendation WHERE report_id = #{reportId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "reportId", column = "report_id"),
            @Result(property = "instrId", column = "instr_id"),
            @Result(property = "applicationId", column = "application_id"),
            @Result(property = "recommendationContent", column = "recommendation_content"),
            @Result(property = "createTime", column = "create_time"),
    })
    TeachingRecommendation getRecommendationContentByReportId(int reportId);


    @Insert("INSERT INTO teaching_recommendation(report_id, instr_id, application_id, recommendation_content, create_time) " +
            "VALUES(#{reportId}, #{instrId}, #{applicationId}, #{recommendationContent}, #{createTime})")
        //@Options(useGeneratedKeys = true, keyProperty = "id")
    int insertTeachingRecommendation(TeachingRecommendation teachingRecommendation);

    @Select("""
            select id from user where role = 3 AND subject_id = (
                        select i.subject_id from report r
                        join student_upload su on su.id = r.upload_id
                        join exercise e on su.exercise_id = e.id
                        join information_form i on e.stu_id = i.stu_id
                        where r.id = #{reportId}
                        order by i.id desc limit 1
                        )
                        ORDER BY RAND()
                        LIMIT 1""")
    int selectRandomInstrId(int reportId);

    @Select("SELECT * from teaching_recommendation where application_id = #{applicationId} order by create_time desc limit 1")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "reportId", column = "report_id"),
            @Result(property = "instrId", column = "instr_id"),
            @Result(property = "applicationId", column = "application_id"),
            @Result(property = "recommendationContent", column = "recommendation_content"),
            @Result(property = "createTime", column = "create_time"),
    })
    TeachingRecommendation checkTeachingRecommendation(int applicationId);
}