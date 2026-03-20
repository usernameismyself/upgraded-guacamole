package com.example.trainDemo.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.trainDemo.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

@Mapper
public interface UserMapper {
    @Select("select * from user where username = #{username}")
    User selectOne(@Param("username") String username);

    @Insert("insert into user (username, password, phone, create_time) values (#{username}, #{password}, #{phone}, #{createTime})")
    int insert(
            @Param("username") String username,
            @Param("password") String password,
            @Param("phone") String phone,
            @Param("createTime") LocalDateTime createTime
    );
}
