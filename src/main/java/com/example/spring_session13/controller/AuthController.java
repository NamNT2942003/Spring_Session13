package com.example.spring_session13.controller;

import com.example.spring_session13.dto.request.LoginRequest;
import com.example.spring_session13.dto.response.JwtResponse;
import com.example.spring_session13.security.UserPrincipal;
import com.example.spring_session13.security.jwt.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtProvider jwtProvider;

    @GetMapping("/test")
    public String testPublicEndpoint() {
        return "Truy cập public endpoint thành công (200 OK) - Không cần đăng nhập!";
    }

    // [THÊM MỚI] Endpoint xử lý đăng nhập và trả về JWT
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {

        // 1. Xác thực tài khoản
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // 2. Set thông tin vào Security Context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 3. Gọi provider để tạo token
        String jwt = jwtProvider.generateToken(authentication);

        // 4. Lấy thông tin UserPrincipal để nhét vào response
        UserPrincipal userDetails = (UserPrincipal) authentication.getPrincipal();

        // 5. Trả về cho client
        return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getUsername()));
    }
}