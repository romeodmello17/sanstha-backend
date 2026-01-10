package com.sanstha.sanstha_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminCreateUserRequest {

    private String firstName;
    private String lastName;
    private String mobile;
    private String city;
    private Integer age;
    private String role;   // USER / ADMIN
}
