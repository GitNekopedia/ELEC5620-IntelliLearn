package com.intellilearn.intellilearn.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Data
@Getter
@Setter
public class ClassSchedule {
    private Integer id;             // 排课ID
    private Integer stuId;          // 学生ID
    private Integer instrId;        // 导师ID
    private Integer subjectId;      // 科目ID
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date time;              // 课程开始时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date endTime;           // 课程结束时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date createTime;        // 创建时间
}
