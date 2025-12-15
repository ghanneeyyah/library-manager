package com.example.library_user_service.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import com.example.library_user_service.dto.CreateUserRequest;
import com.example.library_user_service.dto.UpdateUserRequest;
import com.example.library_user_service.dto.UserResponse;
import com.example.library_user_service.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User toEntity(CreateUserRequest request);

    UserResponse toResponse(User user);

    void updateEntity (UpdateUserRequest request, @MappingTarget User user);
}
