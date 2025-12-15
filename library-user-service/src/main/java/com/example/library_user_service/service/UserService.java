package com.example.library_user_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library_user_service.dto.CreateUserRequest;
import com.example.library_user_service.dto.UpdateUserRequest;
import com.example.library_user_service.dto.UserFilterRequest;
import com.example.library_user_service.dto.UserResponse;
import com.example.library_user_service.exceptions.domain.UserNotFoundException;
import com.example.library_user_service.mappers.UserMapper;
import com.example.library_user_service.model.User;
import com.example.library_user_service.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse createUser(CreateUserRequest createUserRequest){
        if (userRepository.existsByEmail(createUserRequest.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        User user = userMapper.toEntity(createUserRequest);
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    public UserResponse getUser(Long id){
        User userFound = userRepository.findById(id)
            .orElseThrow(()-> new UserNotFoundException(id));
        return userMapper.toResponse(userFound);
    }

    public List<UserResponse> getUsers(UserFilterRequest filter){
        List<User> usersFound = userRepository.findByFilter(filter);
        return usersFound.stream().map(userMapper::toResponse).toList();
    }

    public UserResponse updateUser(UpdateUserRequest updateUserRequest, Long id){
        User userFound = userRepository.findById(id)
            .orElseThrow(()-> new UserNotFoundException(id));
        userMapper.updateEntity(updateUserRequest, userFound);
        userRepository.save(userFound);
        return userMapper.toResponse(userFound);
    }

    public void deleteUser(Long id){
        User userFound = userRepository.findById(id)
            .orElseThrow(()-> new UserNotFoundException(id));
        userRepository.delete(userFound);
    }
    
}
