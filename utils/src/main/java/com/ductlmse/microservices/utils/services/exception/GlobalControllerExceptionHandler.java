package com.ductlmse.microservices.utils.services.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalControllerExceptionHandler {

    record HttpErrorInfo(String errMsg, HttpStatus httpStatus) {}

    @ExceptionHandler(RuntimeException.class)
    public @ResponseBody HttpErrorInfo handleEventProcessingException() {

    }

}
