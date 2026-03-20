package com.example.trainDemo.service.impl;

import com.example.trainDemo.mapper.UserMapper;
import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.User;
import com.example.trainDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public Map<String, Object> register(User user) {
        Map<String, Object> result = new HashMap<>();

        if (user == null) {
            result.put("code", 0);
            result.put("msg", "请求参数不能为空");
            return result;
        }
        String username = user.getUsername() == null ? "" : user.getUsername().trim();
        String password = user.getPassword() == null ? "" : user.getPassword().trim();
        String phone = user.getPhone() == null ? "" : user.getPhone().trim();

        if (username.isEmpty()) {
            result.put("code", 0);
            result.put("msg", "用户名不能为空");
            return result;
        }
        if (password.length() < 6) {
            result.put("code", 0);
            result.put("msg", "密码不能为空且长度至少6位");
            return result;
        }
        if (phone.length() != 11) {
            result.put("code", 0);
            result.put("msg", "手机号格式错误（请输入11位数字）");
            return result;
        }

        User existUser = userMapper.selectOne(username);
        if (existUser != null) {
            result.put("code", 0);
            result.put("msg", "用户名已存在，请更换");
            return result;
        }

        int insert = userMapper.insert(
                username,
                password,
                phone,
                LocalDateTime.now()
        );
        if (insert > 0) {
            result.put("code", 1);
            result.put("msg", "注册成功");
        } else {
            result.put("code", 0);
            result.put("msg", "注册失败，请重试");
        }
        return result;
    }

    @Override
    public Map<String, Object> login(User user) {
        Map<String, Object> result = new HashMap<>();

        if (user == null) {
            result.put("code", 0);
            result.put("msg", "请求参数不能为空");
            return result;
        }
        String username = user.getUsername() == null ? "" : user.getUsername().trim();
        String password = user.getPassword() == null ? "" : user.getPassword().trim();

        if (username.isEmpty()) {
            result.put("code", 0);
            result.put("msg", "用户名不能为空");
            return result;
        }
        if (password.isEmpty()) {
            result.put("code", 0);
            result.put("msg", "密码不能为空");
            return result;
        }
        User existUser = userMapper.selectOne(username);
        if (existUser == null || !existUser.getPassword().equals(password)) {
            result.put("code", 0);
            result.put("msg", "用户名或密码错误");
            return result;
        }
        result.put("code", 1);
        result.put("msg", "登录成功");
        result.put("data", existUser);
        return result;
    }


}