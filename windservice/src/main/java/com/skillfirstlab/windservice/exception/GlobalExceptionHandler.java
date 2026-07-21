package com.skillfirstlab.windservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WindTurbineNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleWindTurbineNotFound(WindTurbineNotFoundException ex) {
        return ex.getMessage();
    }

}