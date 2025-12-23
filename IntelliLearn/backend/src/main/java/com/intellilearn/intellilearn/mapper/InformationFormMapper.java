package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.InformationForm;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

public interface InformationFormMapper {

    @Insert("INSERT INTO Information_Form (stu_id, name, gender, subject_id, grade, email, goal, additionalNotes) " +
            "VALUES (#{stuId}, #{name}, #{gender}, #{subjectId}, #{grade}, #{email}, #{goal}, #{additionalNotes})")
    void insertInformationForm(InformationForm informationForm);

    @Select("SELECT id, stu_id AS stuId, name, gender, subject_id AS subjectId, grade, email, goal, additionalNotes FROM Information_Form WHERE stu_id = #{stuId} ORDER BY id DESC LIMIT 1")
    InformationForm getLatestInformationFormByStuId(Integer stuId);


}
