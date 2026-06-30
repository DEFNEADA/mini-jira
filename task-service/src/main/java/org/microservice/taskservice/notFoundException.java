package org.microservice.taskservice;

public class notFoundException extends RuntimeException {
    public notFoundException(String message) {
        super(message);
    }
}