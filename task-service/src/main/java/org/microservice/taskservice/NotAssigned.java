package org.microservice.taskservice;

public class NotAssigned extends RuntimeException {
    public NotAssigned(String message) {
        super(message);
    }
}
