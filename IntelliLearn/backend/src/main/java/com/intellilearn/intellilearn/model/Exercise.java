package com.intellilearn.intellilearn.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Generated;

import java.time.LocalDateTime;

@Data
public class Exercise {
    private Integer id;
    private Integer stuId;
    private String content;
    private Integer informationFormId;
    private LocalDateTime assignedTime;
    private Integer status;
}
