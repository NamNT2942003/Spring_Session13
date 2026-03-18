package com.example.spring_session13.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.spring_session13.dto.request.EmployeeCreateDTO;
import com.example.spring_session13.model.Employee;
import com.example.spring_session13.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final Cloudinary cloudinary;

    public EmployeeService(EmployeeRepository employeeRepository, Cloudinary cloudinary) {
        this.employeeRepository = employeeRepository;
        this.cloudinary = cloudinary;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee createEmployee(EmployeeCreateDTO dto) throws IOException {
        String avatarUrl = null;

        // 1. Nếu có file đính kèm thì đẩy lên Cloudinary trước
        MultipartFile file = dto.getAvatarFile();
        if (file != null && !file.isEmpty()) {
            // Upload file, ObjectUtils.emptyMap() là config mặc định
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());

            // Lấy URL bảo mật (https) trả về từ Cloudinary
            avatarUrl = uploadResult.get("secure_url").toString();
        }

        // 2. Map dữ liệu từ DTO sang Entity
        Employee newEmployee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .avatarUrl(avatarUrl) // Gán URL vừa lấy được
                .build();

        // 3. Lưu vào Database
        return employeeRepository.save(newEmployee);
    }
}