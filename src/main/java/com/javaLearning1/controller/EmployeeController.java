package com.javaLearning1.controller;

import com.javaLearning1.dto.EmployeeDTO;
import com.javaLearning1.entities.EmployeeEntity;
import com.javaLearning1.exceptions.UserNotFoundException;
import com.javaLearning1.repositories.EmployeeRepository;
import com.javaLearning1.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController @RequestMapping(path = "/employee") public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long inputEmployeeId) {

        Optional<EmployeeDTO> employee = this.employeeService.getEmployeeById(inputEmployeeId);
        return employee.map(employeeDto1 -> ResponseEntity.ok(employeeDto1)).orElseThrow(
                () -> new UserNotFoundException("user not found with id: ".concat(String.valueOf(inputEmployeeId))));
    }

    @GetMapping(path = "/getAll") public List<EmployeeDTO> getAllSavedEmployees() {
        return this.employeeService.getAllEmployees();
    }

    @PostMapping(path = "/saveNew")
    public List<EmployeeDTO> saveEmployeeById(@RequestBody @Valid EmployeeDTO inputEmployee) {

        this.employeeService.saveEmployee(inputEmployee);
        return this.employeeService.getAllEmployees();
    }


}
