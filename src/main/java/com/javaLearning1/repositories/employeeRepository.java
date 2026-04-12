package com.javaLearning1.repositories;

import com.javaLearning1.entities.employeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface employeeRepository extends JpaRepository<employeeEntity, Long> {
}
