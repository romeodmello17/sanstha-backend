package com.sanstha.sanstha_backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanstha.sanstha_backend.dto.LoginRequest;
import com.sanstha.sanstha_backend.dto.LoginResponse;
import com.sanstha.sanstha_backend.dto.RegisterRequest;
import com.sanstha.sanstha_backend.dto.RegisterResponse;
import com.sanstha.sanstha_backend.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;

	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {

		RegisterResponse response = userService.register(request);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

		LoginResponse response = userService.login(request);

		return ResponseEntity.ok(response);
	}

}
