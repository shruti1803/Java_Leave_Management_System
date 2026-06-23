package com.shruti.leave_management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.shruti.leave_management.dto.EmployeeRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/employee")
    public Map<String, Object> getEmployee() {

        return Map.of(
                "id", 1,
                "name", "Shruti",
                "role", "Java Developer"
        );
    }
    @PostMapping("/employee")
    public String createEmployee(
            @RequestBody EmployeeRequest request) {

        return "Employee Created: "
                + request.getName()
                + " - "
                + request.getRole();
    }
}