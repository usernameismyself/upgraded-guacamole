package com.example.trainDemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/page")
public class PageController {

    @GetMapping("/train-list")
    public String trainList() {
        return "train-list";
    }

    @GetMapping("/myOrder")
    public String myOrder() {
        return "myOrder";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/train")
    public String train() {
        return "train-list";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }
}