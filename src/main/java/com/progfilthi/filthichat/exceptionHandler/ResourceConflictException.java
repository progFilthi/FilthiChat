package com.progfilthi.filthichat.exceptionHandler;

public class ResourceConflictException extends RuntimeException {
    public ResourceConflictException(String message) {
        super(message);
    }
}
