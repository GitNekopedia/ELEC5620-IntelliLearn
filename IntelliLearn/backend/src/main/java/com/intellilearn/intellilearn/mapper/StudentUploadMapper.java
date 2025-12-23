package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.StudentUpload;
import org.apache.ibatis.annotations.*;

@Mapper
public interface StudentUploadMapper {

    @Insert("INSERT INTO student_upload (exercise_id, stu_id, upload_time, content) " +
            "VALUES (#{exerciseId}, #{stuId}, #{uploadTime}, #{content})")
    void insertStudentUpload(StudentUpload studentUpload);

    @Select("SELECT * FROM student_upload WHERE stu_id = #{stuId} ORDER BY upload_time DESC LIMIT 1")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "exerciseId", column = "exercise_id"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "uploadTime", column = "upload_time"),
            @Result(property = "content", column = "content")
    })    StudentUpload getLatestUploadByStuId(Integer stuId);

    @Select("SELECT * FROM student_upload where id=#{uploadId}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "exerciseId", column = "exercise_id"),
            @Result(property = "stuId", column = "stu_id"),
            @Result(property = "uploadTime", column = "upload_time"),
            @Result(property = "content", column = "content")
    })
    StudentUpload getLatestUploadById(int uploadId);

}