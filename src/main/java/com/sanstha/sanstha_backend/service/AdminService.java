package com.sanstha.sanstha_backend.service;

import com.sanstha.sanstha_backend.dto.AdminCreateUserRequest;
import com.sanstha.sanstha_backend.dto.UserResponse;
import com.sanstha.sanstha_backend.entity.Role;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(user -> UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .active(user.getActive())
                .build())
        		.toList();
    }
    
    public void createUser(AdminCreateUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.valueOf(request.getRole()))
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
    }

}
