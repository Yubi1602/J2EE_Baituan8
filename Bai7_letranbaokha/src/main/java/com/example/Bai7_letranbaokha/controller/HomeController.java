package com.example.Bai7_letranbaokha.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // Trả về trang chủ điều hướng (Dashboard)
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}