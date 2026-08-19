package com.example.storage_mangment.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserExistException.class)
    public ResponseEntity<Map<String, String>>handleUserExistException(UserExistException e){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("massage", e.getMessage()));
    }

}

