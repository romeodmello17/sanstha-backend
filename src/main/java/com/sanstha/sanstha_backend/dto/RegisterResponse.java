package com.sanstha.sanstha_backend.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterResponse {

	private Long userId;
	
	private String name;
	
	private String email;
	
	private String role;
	
	private String message;
}
