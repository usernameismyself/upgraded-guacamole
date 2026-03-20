package com.example.trainDemo.controller;

import com.example.trainDemo.pojo.User;
import com.example.trainDemo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/user")
@SessionAttributes({"user"})
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user, HttpSession session) {
        Map<String, Object> result = userService.login(user);
        if ((Integer) result.get("code") == 1) {
            User loginUser = (User) result.get("data");
            session.setAttribute("user", loginUser);
        }
        return result;
    }

    @GetMapping("/checkLogin")
    public Map<String, Object> checkLogin(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            result.put("code", 0);
            result.put("msg", "未登录");
        } else {
            result.put("code", 1);
            result.put("msg", "已登录");
        }
        return result;
    }

    @GetMapping("/getLoginUser")
    public Map<String, Object> getLoginUser(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            result.put("code", 0);
            result.put("msg", "未登录");
        } else {
            result.put("code", 1);
            result.put("msg", "获取成功");
            result.put("data", user.getUsername());
        }
        return result;
    }

    @GetMapping("/logout")
    public Map<String, Object> logout(HttpSession session, SessionStatus sessionStatus) {
        session.removeAttribute("user");
        sessionStatus.setComplete();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 1);
        result.put("msg", "退出登录成功");
        return result;
    }

    @PostMapping("/getUserInfo")
    public Map<String, Object> getUserInfo(@SessionAttribute("user") User user) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 1);
        result.put("data", user);
        return result;
    }

    @GetMapping("/currentUserId")
    public Map<String, Object> getCurrentUserId(HttpSession session) {
        Map<String, Object> res = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            res.put("code", 0);
            res.put("msg", "未登录");
        } else {
            res.put("code", 1);
            res.put("data", user.getId());
        }
        return res;
    }
}