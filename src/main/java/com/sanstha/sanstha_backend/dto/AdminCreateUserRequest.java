package com.sanstha.sanstha_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminCreateUserRequest {
    private String name;
    private String email;
    private String password;
    private String role; 
}

