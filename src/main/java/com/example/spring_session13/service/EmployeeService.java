package com.example.spring_session13.service;

import com.example.spring_session13.model.Employee;
import com.example.spring_session13.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Đánh dấu đây là Bean xử lý nghiệp vụ
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Dependency Injection thông qua Constructor
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        // Nếu có logic tính toán lương, kiểm tra quyền hạn... thì viết ở đây
        return employeeRepository.findAll();
    }
}