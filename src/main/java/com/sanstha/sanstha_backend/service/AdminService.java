package com.sanstha.sanstha_backend.service;

import com.sanstha.sanstha_backend.dto.AdminCreateUserRequest;
import com.sanstha.sanstha_backend.dto.UserResponse;
import com.sanstha.sanstha_backend.entity.Role;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .mobile(user.getMobile())
                        .role(user.getRole().name())
                        .active(user.getActive())
                        .build())
                .toList();
    }

    public void createUser(AdminCreateUserRequest request) {

        if (userRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile already exists");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .mobile(request.getMobile())
                .city(request.getCity())
                .age(request.getAge())
                .role(Role.valueOf(request.getRole()))
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
    }
}
