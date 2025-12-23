package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.Subject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SubjectMapper {

    @Select("SELECT * from subject")
    List<Subject> getSubjects();

    @Select("SELECT subject from subject where id = #{id}")
    String getSubjectNameBySubjectId(int id);
}
