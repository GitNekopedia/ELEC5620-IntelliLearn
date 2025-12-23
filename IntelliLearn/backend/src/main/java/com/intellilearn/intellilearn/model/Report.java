package com.intellilearn.intellilearn.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class Report {
    @NotNull
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "upload_id")
    private int uploadId;

    @Column(name = "report_content")
    private String reportContent;

    @Column(name = "report_time")
    private LocalDateTime reportTime;

}
