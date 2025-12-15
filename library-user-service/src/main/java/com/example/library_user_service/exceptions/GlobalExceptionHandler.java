package com.example.library_user_service.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.library_user_service.dto.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    //handle costum errors
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse> handleAppException(AppException ex){
        ErrorResponse error= new ErrorResponse();
        error.setStatus(ex.getStatusCode());
        error.setMessage(ex.getMessage());
        return ResponseEntity.status(500).body(error);
    }

     // Handles other unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(500);
        error.setMessage("Internal server error: " + ex.getMessage());
        return ResponseEntity.status(500).body(error);
    }

}
