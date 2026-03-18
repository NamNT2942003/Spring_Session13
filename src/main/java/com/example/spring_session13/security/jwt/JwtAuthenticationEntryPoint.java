package com.example.spring_session13.security.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException, ServletException {

        // Thiết lập Header trả về là JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        // Thiết lập HTTP Status Code là 401 Unauthorized
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // Lấy thông điệp lỗi chi tiết do JwtAuthenticationFilter gửi sang (nếu có)
        String detailedError = (String) request.getAttribute("jwt_error");
        String message = detailedError != null ? detailedError : "Unauthorized: Token không hợp lệ hoặc không có Token";

        // Build cục JSON Body
        final Map<String, Object> body = new HashMap<>();
        body.put("status", HttpServletResponse.SC_UNAUTHORIZED);
        body.put("error", "Unauthorized");
        body.put("message", message);
        body.put("path", request.getServletPath());

        // Dùng ObjectMapper của Jackson để write Map thành chuỗi JSON bắn về Client
        final ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(), body);
    }
}