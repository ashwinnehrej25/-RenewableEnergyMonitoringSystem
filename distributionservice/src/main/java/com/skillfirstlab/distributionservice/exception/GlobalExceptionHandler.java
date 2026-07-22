package com.skillfirstlab.distributionservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DistributionException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleDistributionException(DistributionException ex) {
        return ex.getMessage();
    }

}