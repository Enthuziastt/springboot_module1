package com.javaLearning1.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.util.List;

@Builder @Data public class ApiError {

    private String message;
    private HttpStatusCode statusCode;
    private List<String> subErrors;

}
