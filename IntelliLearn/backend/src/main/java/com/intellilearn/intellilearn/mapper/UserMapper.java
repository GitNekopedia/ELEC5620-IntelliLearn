package com.intellilearn.intellilearn.mapper;

import com.intellilearn.intellilearn.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

/**
* @author 15PRO
* @description 针对表【user】的数据库操作Mapper
* @createDate 2024-10-16 12:27:37
* @Entity com.intellilearn.intellilearn.model.User
*/
public interface UserMapper{
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    // 查询是否存在相同用户名的用户
    @Select("SELECT COUNT(*) > 0 FROM user WHERE username = #{username}")
    boolean existsByUsername(String username);

    // 插入新用户
    @Insert("INSERT INTO user (username, password, role, subject_id, status, create_time, update_time, isdelete) " +
            "VALUES (#{username}, #{password}, #{role}, #{subjectId}, #{status}, #{createTime}, #{updateTime}, #{isDelete})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int registerStu(User user);


    @Select("SELECT role from user where id = #{userId}")
    int findRoleById(int userId);
}




