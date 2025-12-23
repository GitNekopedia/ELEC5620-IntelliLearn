package com.intellilearn.intellilearn.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Getter
@Setter
public class StudentUpload {
    private Integer id;               // 主键 ID
    private Integer exerciseId;       // 对应的练习 ID
    private Integer stuId;            // 学生 ID
    private Date uploadTime;          // 上传时间
    private String content;           // 上传内容，包括练习和学生答案
}
