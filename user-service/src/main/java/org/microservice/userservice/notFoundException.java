package org.microservice.userservice;

public class notFoundException extends RuntimeException {
    public notFoundException(String message) {
        super(message);
    }
}