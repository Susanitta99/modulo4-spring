package com.example.modulo4;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpException.class)
    public ResponseEntity<String> manejarHttpException(HttpException e) {
        return ResponseEntity
                .status(e.getStatus())
                .body(e.getMessage());
    }
}
