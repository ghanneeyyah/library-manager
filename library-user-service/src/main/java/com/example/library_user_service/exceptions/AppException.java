package com.example.library_user_service.exceptions;

import lombok.Getter;

@Getter
public abstract class AppException extends RuntimeException {
    private final int statusCode;

    public AppException(String message, int statusCode){
        super(message);
        this.statusCode = statusCode;
    }

}
