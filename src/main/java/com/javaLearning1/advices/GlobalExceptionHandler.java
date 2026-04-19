package com.javaLearning1.advices;


import com.javaLearning1.exceptions.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice public class GlobalExceptionHandler {


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleUserNotFoundException(UserNotFoundException exception) {
        ApiError exceptionObj =
                ApiError.builder().message(exception.getMessage()).statusCode(HttpStatus.NOT_FOUND).build();
        return handleUserResponseEntity(exceptionObj);
    }

    private ResponseEntity<ApiResponse<?>> handleUserResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError), apiError.getStatusCode());

    }
}