package com.example.library_user_service.exceptions.domain;

import com.example.library_user_service.dto.UserFilterRequest;
import com.example.library_user_service.exceptions.NotFoundException;

public class UserNotFoundException extends NotFoundException {

    public UserNotFoundException(Long id) {
        super("User with id" + id + "Not Found");
    }
    
    public UserNotFoundException(UserFilterRequest filter){
        super("Users with" + filter + "Not Found");
    }
}
