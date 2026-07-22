package com.skillfirstlab.batteryservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BatteryNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleBatteryNotFound(BatteryNotFoundException ex) {
        return ex.getMessage();
    }

}