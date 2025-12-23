package com.intellilearn.intellilearn;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.intellilearn.intellilearn.mapper")
public class IntelliLearnApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntelliLearnApplication.class, args);
    }

}
