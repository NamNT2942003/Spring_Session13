package com.example.spring_session13.controller;

import com.example.spring_session13.dto.request.EmployeeCreateDTO;
import com.example.spring_session13.model.Employee;
import com.example.spring_session13.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // Endpoint POST nhận multipart/form-data
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createEmployee(@ModelAttribute EmployeeCreateDTO employeeCreateDTO) {
        try {
            Employee savedEmployee = employeeService.createEmployee(employeeCreateDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi khi upload ảnh: " + e.getMessage());
        }
    }
}