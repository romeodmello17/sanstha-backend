package com.sanstha.sanstha_backend.service;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sanstha.sanstha_backend.dto.LoginRequest;
import com.sanstha.sanstha_backend.dto.LoginResponse;
import com.sanstha.sanstha_backend.dto.RegisterRequest;
import com.sanstha.sanstha_backend.dto.RegisterResponse;
import com.sanstha.sanstha_backend.entity.Role;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.exception.UserAlreadyExistsException;
import com.sanstha.sanstha_backend.repository.UserRepository;
import com.sanstha.sanstha_backend.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;

	public RegisterResponse register(RegisterRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new UserAlreadyExistsException("Email already exists");
		}

		User user = User.builder().name(request.getName()).email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword())).role(Role.USER).active(true)
				.createdAt(LocalDateTime.now()).build();

		User savedUser = userRepository.save(user);

		return RegisterResponse.builder().userId(savedUser.getId()).name(savedUser.getName())
				.email(savedUser.getEmail()).role(savedUser.getRole().name()).message("Registration successful")
				.build();
	}

	public LoginResponse login(LoginRequest request) {

		User user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new RuntimeException("Invalid Credential"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new RuntimeException("Invalid Credential");
		}

		if (!user.getActive()) {
			throw new RuntimeException("Account Disabled");
		}

		String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

		return LoginResponse.builder().token(token).role(user.getRole().name()).message("Login Successful").build();
	}

}
