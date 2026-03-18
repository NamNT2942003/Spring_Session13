package com.example.spring_session13.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // Bắt buộc đổi tên bảng để tránh lỗi reserved keyword trong PostgreSQL
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // Nơi lưu chuỗi đã được mã hóa bằng BCrypt

    @Column(nullable = false)
    private String role; // Ví dụ: "ROLE_USER", "ROLE_ADMIN"

    @Column(nullable = false)
    private boolean enabled = true; // Cờ kích hoạt tài khoản
}