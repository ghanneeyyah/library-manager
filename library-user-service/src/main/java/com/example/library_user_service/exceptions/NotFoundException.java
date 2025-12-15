package com.example.library_user_service.exceptions;

public class NotFoundException extends AppException {

    public NotFoundException(String message) {
        super(message, 404 );
    }

}
