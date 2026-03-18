package com.example.spring_session13.dto.request;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data // Tự sinh Getter/Setter qua Lombok
public class EmployeeCreateDTO {
    private String fullName;
    private String email;
    private String department;

    // Thuộc tính này dùng để hứng file ảnh từ Postman/Frontend gửi lên
    private MultipartFile avatarFile;
}