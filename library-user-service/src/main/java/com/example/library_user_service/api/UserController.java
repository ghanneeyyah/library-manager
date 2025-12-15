package com.example.library_user_service.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_user_service.dto.CreateUserRequest;
import com.example.library_user_service.dto.UpdateUserRequest;
import com.example.library_user_service.dto.UserFilterRequest;
import com.example.library_user_service.dto.UserResponse;
import com.example.library_user_service.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserResponse postUser(@RequestBody CreateUserRequest createUserRequest) {     
        return userService.createUser(createUserRequest);
    }

    @GetMapping("/{user_id}")
    public UserResponse getUser(@RequestParam Long userId) {
        return userService.getUser(userId);
    }

    @GetMapping("/{filter}")
    public List<UserResponse> getMethodName(@RequestParam UserFilterRequest filter) {
        return userService.getUsers(filter);
    }
    

    @PutMapping("/{id}")
    public UserResponse putMethodName(@PathVariable Long id, @RequestBody UpdateUserRequest updateUserRequest) {
        return userService.updateUser(updateUserRequest, id);
    }
    
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }
}
