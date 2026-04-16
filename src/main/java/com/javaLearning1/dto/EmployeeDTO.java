package com.javaLearning1.dto;

import com.javaLearning1.annotations.InputAgeValidation;
import lombok.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode @Component public class EmployeeDTO {

    private String name;
    private String email;
    @InputAgeValidation private Long age;
    private LocalDate dateOfJoining;
    private Boolean isActive;

}
