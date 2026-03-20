package com.example.trainDemo.service;

import com.example.trainDemo.pojo.Result;
import com.example.trainDemo.pojo.User;

import java.util.Map;

public interface UserService {
    Map<String, Object> register(User user);

    Map<String,Object> login(User user);
}
