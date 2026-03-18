package com.example.spring_session13.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @GetMapping("/test")
    public String testPublicEndpoint() {
        return "Truy cập public endpoint thành công (200 OK) - Không cần đăng nhập!";
    }
}