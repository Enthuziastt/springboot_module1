package com.javaLearning1.advices;


import com.javaLearning1.exceptions.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice public class GlobalExceptionHandler {


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiError> handleUserNotFoundException(UserNotFoundException exception) {
        ApiError exceptionObj =
                ApiError.builder().message(exception.getMessage()).statusCode(HttpStatus.NOT_FOUND).build();
        return new ResponseEntity<>(exceptionObj, HttpStatus.NOT_FOUND);
    }

}