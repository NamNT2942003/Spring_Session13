package com.example.spring_session13.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Kích hoạt tùy chỉnh Spring Security
public class SecurityConfig {

    // Bean này giúp mã hóa mật khẩu một chiều bằng thuật toán BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bean này định nghĩa các "chốt chặn" (Filter) cho HTTP request
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Tắt CSRF (Cross-Site Request Forgery)
                // Cực kỳ quan trọng với REST API vì chúng ta không dùng Session/Cookie của trình duyệt
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Phân quyền truy cập các Endpoints
                .authorizeHttpRequests(auth -> auth
                        // Mở cửa tự do cho tất cả API bắt đầu bằng /api/v1/auth/
                        .requestMatchers("/api/v1/auth/**").permitAll()

                        // Mọi request khác (bao gồm cả /api/v1/employees) đều bắt buộc phải đăng nhập
                        .anyRequest().authenticated()
                )

                // 3. Giữ lại phương thức Basic Auth để bạn test qua Postman
                // (Không cấu hình .formLogin() nên mặc định sẽ không có giao diện HTML)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}