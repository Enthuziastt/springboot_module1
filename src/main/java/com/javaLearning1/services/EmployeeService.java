package com.javaLearning1.services;


import com.javaLearning1.dto.EmployeeDTO;
import com.javaLearning1.entities.EmployeeEntity;
import com.javaLearning1.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository,
                           ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = this.employeeRepository.findAll();
        return employeeEntities.stream().map(employeeEntity -> this.modelMapper.map(employeeEntity, EmployeeDTO.class))
                               .collect(Collectors.toList());
    }

    public void saveEmployee(EmployeeDTO employeeDTO) {

        EmployeeEntity inputEmployee = this.modelMapper.map(employeeDTO, EmployeeEntity.class);
        this.employeeRepository.save(inputEmployee);
    }

    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        return this.employeeRepository.findById(id)
                                      .map(employeeEntity -> this.modelMapper.map(employeeEntity, EmployeeDTO.class));

    }
}
