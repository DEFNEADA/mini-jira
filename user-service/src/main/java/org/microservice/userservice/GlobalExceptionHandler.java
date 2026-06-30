package org.microservice.userservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(notFoundException.class)
    public ResponseEntity<String> handleNotFound(notFoundException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}