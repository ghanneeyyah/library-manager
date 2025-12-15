package com.example.library_user_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library_user_service.dto.UserFilterRequest;
import com.example.library_user_service.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    List<User> findByFilter(UserFilterRequest filter);
    
}
