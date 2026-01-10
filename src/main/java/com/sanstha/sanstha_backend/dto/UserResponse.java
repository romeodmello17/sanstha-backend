package com.sanstha.sanstha_backend.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String mobile;
    private String role;
    private Boolean active;
}

