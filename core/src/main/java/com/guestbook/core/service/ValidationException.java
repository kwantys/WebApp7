package com.guestbook.core.service;
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
