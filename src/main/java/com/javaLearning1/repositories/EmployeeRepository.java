package com.javaLearning1.repositories;

import com.javaLearning1.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
