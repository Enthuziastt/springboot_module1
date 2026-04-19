package com.javaLearning1.advices;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data public class ApiResponse<t> {

    private LocalDateTime localTimeStamp;
    private t data;
    private ApiError apiError;

    public ApiResponse() {

        this.localTimeStamp = LocalDateTime.now();
    }

    public ApiResponse(ApiError apiError) {

        this();
        //        we are alwways initializing the default constructor too
        this.apiError = apiError;
    }

    public ApiResponse(t data) {
        this();
        this.data = data;
    }

}
