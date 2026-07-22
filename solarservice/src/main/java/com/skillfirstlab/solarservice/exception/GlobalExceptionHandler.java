package com.skillfirstlab.solarservice.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SolarPanelNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleSolarPanelNotFound(SolarPanelNotFoundException ex) {
        return ex.getMessage();
    }

}