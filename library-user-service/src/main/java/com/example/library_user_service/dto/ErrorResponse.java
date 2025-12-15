package com.example.library_user_service.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorResponse {
    private String message;
    private int status;
    private LocalDateTime timeStamp;

    public ErrorResponse(LocalDateTime timeStamp){
        this.timeStamp = timeStamp;
    }

    public ErrorResponse() {
        //TODO Auto-generated constructor stub
    }
}
