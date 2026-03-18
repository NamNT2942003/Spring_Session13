package com.example.spring_session13.repository;

import com.example.spring_session13.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository // Đánh dấu đây là một Bean thao tác với data
public class EmployeeRepository {

    public List<Employee> findAll() {
        // Sau này chỗ này sẽ là code gọi xuống Database thật
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 1500.0),
                new Employee(2L, "Tran Thi B", 2000.0),
                new Employee(3L, "Le Van C", 1800.0)
        );
    }
}