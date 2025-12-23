package com.intellilearn.intellilearn.model;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class InformationForm {
    private Integer id;               // 主键
    private Integer stuId;            // 学生ID
    private String name;              // 学生姓名
    private String gender;            // 性别
    @Column(name = "subject_id")
    private Integer subjectId;        // 学科ID
    private String grade;             // 年级
    private String email;             // 邮箱
    private String goal;              // 学习目标
    private String additionalNotes;   // 额外备注
}
