package com.example.library_user_service.dto;

import com.example.library_user_service.model.enums.Role;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserFilterRequest {
    private String username;

    private String email;

    private Role role;
}
