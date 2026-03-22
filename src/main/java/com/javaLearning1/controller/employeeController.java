package com.javaLearning1.controller;

import com.javaLearning1.dto.employeeDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController @RequestMapping(path = "/employee") public class employeeController {

    @GetMapping(path = "/{employeeId}")
    private employeeDTO getEmployeeById(@PathVariable(name = "employeeId") Integer inputEmployeeId) {
        return new employeeDTO(100L, "prabhat", "prabhatyagi15032001@gmail.com", 25, LocalDate.of(2023, 2, 1), true);
    }
}
