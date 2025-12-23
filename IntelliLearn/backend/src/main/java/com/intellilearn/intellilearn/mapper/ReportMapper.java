package com.intellilearn.intellilearn.mapper;// ReportMapper.java
import com.intellilearn.intellilearn.model.Report;
import org.apache.ibatis.annotations.*;

import java.util.Date;

@Mapper
public interface ReportMapper {


    // 2. Method to insert a new report tuple into Report table
    @Insert("INSERT INTO report (upload_id, report_content, report_time) " +
            "VALUES (#{uploadId}, #{reportContent}, #{reportTime})")
    int insertReport(Report report);

    //Method to get report content based on upload stuid
    @Select("SELECT r.* FROM report r join student_upload su on r.upload_id = su.id where su.stu_id = #{stuId} order by report_time desc limit 1")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "uploadId", column = "upload_id"),
            @Result(property = "reportContent", column = "report_content"),
            @Result(property = "reportTime", column = "report_time"),
    })
    Report getReportByStuId(Integer stuId);

    @Select("SELECT * from report where id = #{reportId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "uploadId", column = "upload_id"),
            @Result(property = "reportContent", column = "report_content"),
            @Result(property = "reportTime", column = "report_time"),
    })
    Report getReportById(int reportId);
}

