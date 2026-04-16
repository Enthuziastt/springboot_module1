package com.javaLearning1.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = {InputAgeValidator.class})

public @interface InputAgeValidation {

//    this is the default code we need to add
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    String message() default "age cannot be greater than 60";
}
