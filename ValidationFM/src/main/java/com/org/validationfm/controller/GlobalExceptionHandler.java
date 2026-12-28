package com.org.validationfm.controller;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationErrors(MethodArgumentNotValidException ex){
       
       Map<String,String> filedErrors= new HashMap<>();

       for(FieldError error: ex.getBindingResult().getFieldErrors())
       {
        filedErrors.put(error.getField(),error.getDefaultMessage());
       }

        Map<String,Object> body=Map.of(
            "timestamp",Instant.now().toString(),
            "status",HttpStatus.BAD_REQUEST.value(),
            "error","ValidationFailed",
            "details",filedErrors
        );
        return ResponseEntity.badRequest().body(body);
    }

}
