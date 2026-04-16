package com.javaLearning1.controller;

import com.javaLearning1.dto.EmployeeDTO;
import com.javaLearning1.entities.EmployeeEntity;
import com.javaLearning1.repositories.EmployeeRepository;
import com.javaLearning1.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController @RequestMapping(path = "/employee") public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long inputEmployeeId) {
        return this.employeeService.getEmployeeById(inputEmployeeId);

    }

    @PostMapping(path = "/saveNew")
    public List<EmployeeDTO> saveEmployeeById(@RequestBody @Valid EmployeeDTO inputEmployee) {

        this.employeeService.saveEmployee(inputEmployee);
        return this.employeeService.getAllEmployees();
    }
}
