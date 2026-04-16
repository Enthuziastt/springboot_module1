package com.javaLearning1.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class InputAgeValidator implements ConstraintValidator<InputAgeValidation, Long> {


    @Override public boolean isValid(Long inputAge,
                                     ConstraintValidatorContext constraintValidatorContext) {
        boolean r = inputAge < 60;
        System.out.println(inputAge + " which is greater than 60, and therefore returns: " + r);
        return inputAge < 60;

    }
}
