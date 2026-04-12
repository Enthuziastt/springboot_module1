package com.javaLearning1.controller;

import com.javaLearning1.dto.employeeDTO;
import com.javaLearning1.entities.employeeEntity;
import com.javaLearning1.repositories.employeeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;


@RestController @RequestMapping(path = "/employee") public class employeeController {

    private final employeeRepository employeeRepository;

    public employeeController(employeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping(path = "/{employeeId}")
    public employeeEntity getEmployeeById(@PathVariable(name = "employeeId") Long inputEmployeeId) {
        //              we want to instead return a jpa object instead
        return this.employeeRepository.findById(inputEmployeeId).orElse(null);

        //        return new employeeDTO(100L, "prabhat", "prabhatyagi15032001@gmail.com", 25, LocalDate.of(2023, 2,
        //        1), true);
    }

    @PostMapping(path = "/saveNew")
    public List<employeeEntity> saveEmployeeById(@RequestBody employeeEntity inputEmployee) {

        System.out.println(inputEmployee.toString());

        this.employeeRepository.save(inputEmployee);
        return this.employeeRepository.findAll();
    }
}
