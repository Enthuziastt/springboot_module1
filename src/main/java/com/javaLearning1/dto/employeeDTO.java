package com.javaLearning1.dto;

import lombok.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode @Component public class employeeDTO {


    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate dateOfJoining;
    private Boolean isActive;

}
