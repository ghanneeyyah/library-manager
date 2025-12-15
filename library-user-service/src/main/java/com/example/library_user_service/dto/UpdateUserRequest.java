package com.example.library_user_service.dto;

import com.example.library_user_service.model.enums.Role;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    private String username;

    @Email(message = "Invalid email")
    private String email;

    private Role role;


}
