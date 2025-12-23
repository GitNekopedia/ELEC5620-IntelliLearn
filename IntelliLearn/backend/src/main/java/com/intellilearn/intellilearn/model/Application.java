package com.intellilearn.intellilearn.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class Application {
    private int id;
    private int stuId;
    private int instrId;
    private LocalDateTime firstPreference;
    private LocalDateTime secondPreference;
    private LocalDateTime thirdPreference;
    private int status;
}
