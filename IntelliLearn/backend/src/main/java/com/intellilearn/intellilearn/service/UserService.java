package com.intellilearn.intellilearn.service;

import org.springframework.http.ResponseEntity;


/**
* @author 15PRO
* @description 针对表【user】的数据库操作Service
* @createDate 2024-10-16 12:27:37
*/
public interface UserService{

    public int registerStu(String userName,String password);
    public int registerIns(String userName,String password, Integer subjectId);

    ResponseEntity<String> login(String username, String password);
}
