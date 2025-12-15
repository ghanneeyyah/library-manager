package com.example.library_user_service.exceptions;

public class BadRequestException extends AppException {

    public BadRequestException(String message) {
        super(message, 400);
    }
    
}
