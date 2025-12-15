package com.example.library_user_service.exceptions;

public class ConflictException extends AppException{

    public ConflictException(String message) {
        super(message, 409);
    }
    
}
