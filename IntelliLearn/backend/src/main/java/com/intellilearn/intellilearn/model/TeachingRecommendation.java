package com.intellilearn.intellilearn.model;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Getter
@Setter
public class TeachingRecommendation {
    private int id;
    private int reportId;
    private int instrId;
    private int applicationId;
    private String recommendationContent;
    private LocalDateTime createTime;

}