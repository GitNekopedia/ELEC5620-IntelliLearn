package com.intellilearn.intellilearn.service.impl;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import com.intellilearn.intellilearn.model.User;
import com.intellilearn.intellilearn.service.UserService;
import com.intellilearn.intellilearn.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;


import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
* @author 15PRO
* @description 针对表【user】的数据库操作Service实现
* @createDate 2024-10-16 12:27:37
*/
@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserMapper userMapper;  // 使用MyBatis的Mapper

    @Autowired
    private SecretKey secretKey;

    @Autowired
    private JwtUtil jwtUtil;


    public static final String SALT = "SALT";


    @Override
    public int registerStu(String userName, String password) {
        // 检查用户名是否已存在
        if (userMapper.existsByUsername(userName)) {
            return -1; // 用户名已存在
        }

        String encryptPassword = DigestUtils.md5DigestAsHex((password + SALT).getBytes());

        User user = new User();
        user.setUsername(userName);
        user.setPassword(encryptPassword);
        user.setRole(2);

        // 设置其他默认值
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        user.setIsDelete(0);  // 表示未删除
        user.setStatus(1);  // 活跃状态

        // 插入用户数据到数据库
        return userMapper.registerStu(user);

    }

    @Override
    public int registerIns(String userName, String password, Integer subjectId) {
        // 检查用户名是否已存在
        if (userMapper.existsByUsername(userName)) {
            return -1; // 用户名已存在
        }

        String encryptPassword = DigestUtils.md5DigestAsHex((password + SALT).getBytes());

        User user = new User();
        user.setUsername(userName);
        user.setPassword(encryptPassword);
        user.setRole(3);
        user.setSubjectId(subjectId);

        // 设置其他默认值
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        user.setIsDelete(0);  // 表示未删除
        user.setStatus(1);  // 活跃状态

        // 插入用户数据到数据库
        return userMapper.registerStu(user);

    }

    @Override
    public ResponseEntity<String> login(String username, String password) {
        // 查找用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return null; // 用户不存在
        }
        // 对输入的密码进行加盐和加密
        String saltedPassword = password + SALT;
        String encryptPassword = DigestUtils.md5DigestAsHex(saltedPassword.getBytes());

        // 比较加密后的密码是否匹配
        if (!encryptPassword.equals(user.getPassword())) {
            return null; // 密码不匹配
        }

        // 登录成功，生成 JWT 令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("username", user.getUsername());
        String token = jwtUtil.generateToken(claims);

        // 返回登录成功响应，包含令牌
        return ResponseEntity.ok().body(token);
    }
}




