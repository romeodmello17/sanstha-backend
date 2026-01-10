package com.sanstha.sanstha_backend.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanstha.sanstha_backend.dto.JwtResponse;
import com.sanstha.sanstha_backend.dto.LoginRequest;
import com.sanstha.sanstha_backend.dto.LoginResponse;
import com.sanstha.sanstha_backend.dto.OtpRequest;
import com.sanstha.sanstha_backend.dto.OtpVerifyRequest;
import com.sanstha.sanstha_backend.dto.RegisterRequest;

import com.sanstha.sanstha_backend.entity.OtpCode;
import com.sanstha.sanstha_backend.entity.Role;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.repository.OtpRepository;
import com.sanstha.sanstha_backend.repository.UserRepository;
import com.sanstha.sanstha_backend.service.UserService;
import com.sanstha.sanstha_backend.util.JwtUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;
	private final UserRepository userRepository;
	private final OtpRepository otpRepository;
	private final JwtUtil jwtUtil;
	

	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest request) {

	    if (userRepository.existsByMobile(request.getMobile())) {
	        throw new RuntimeException("Mobile already registered");
	    }

	    // Spiritual Initiation conditional validation
	    if (Boolean.TRUE.equals(request.getSpiritualInitiation())) {
	        if (request.getInitiationDate() == null ||
	            request.getInitiationPlace() == null ||
	            request.getInitiationPlace().isBlank()) {

	            throw new RuntimeException("Initiation Date and Place are required");
	        }
	    }

	    // Allowed Wari options
	    List<String> allowedWaris = List.of(
	        "Alandi", "Trimbakesh", "Pandharpur",
	        "Aashadi", "Kartike", "Maagh"
	    );

	    if (request.getWariParticipation() != null) {
	        for (String wari : request.getWariParticipation()) {
	            if (!allowedWaris.contains(wari)) {
	                throw new RuntimeException("Invalid Wari selection: " + wari);
	            }
	        }
	    }

	    String wariString = request.getWariParticipation() == null
	            ? null
	            : String.join(",", request.getWariParticipation());

	    User user = User.builder()
	            .firstName(request.getFirstName())
	            .lastName(request.getLastName())
	            .fullAddress(request.getFullAddress())
	            .villageAddress(request.getVillageAddress())
	            .city(request.getCity())
	            .aadharNumber(request.getAadharNumber())
	            .mobile(request.getMobile())
	            .age(request.getAge())

	            .isMalkariDevotee(request.getIsMalkariDevotee())

	            .spiritualInitiation(request.getSpiritualInitiation())
	            .initiationDate(request.getInitiationDate())
	            .initiationPlace(request.getInitiationPlace())

	            .wariParticipation(wariString)
	            .devoteeType(request.getDevoteeType())

	            .role(Role.USER)
	            .active(true)
	            .createdAt(LocalDateTime.now())
	            .build();

	    userRepository.save(user);

	    return ResponseEntity.ok("Registered successfully");
	}


	@PostMapping("/send-otp")
	public String sendOtp(@RequestBody OtpRequest request) {

	    // DELETE OLD OTP FIRST
	    otpRepository.deleteByMobile(request.getMobile());

	    String otp = String.valueOf(new Random().nextInt(900000) + 100000);

	    OtpCode otpCode = OtpCode.builder()
	            .mobile(request.getMobile())
	            .otp(otp)
	            .expiryTime(LocalDateTime.now().plusMinutes(5))
	            .build();

	    otpRepository.save(otpCode);

	    System.out.println("OTP: " + otp);
	    System.out.println("Mobile received: " + request.getMobile());

	    return "OTP sent successfully";
	}
	
	@PostMapping("/verify-otp")
	public ResponseEntity<?> verifyOtp(@RequestBody OtpVerifyRequest request) {

	    OtpCode otpCode = otpRepository.findByMobile(request.getMobile())
	            .orElseThrow(() -> new RuntimeException("OTP not found"));

	    if (otpCode.getExpiryTime().isBefore(LocalDateTime.now())) {
	        throw new RuntimeException("OTP expired");
	    }

	    if (!otpCode.getOtp().equals(request.getOtp())) {
	        throw new RuntimeException("Invalid OTP");
	    }

	    User user = userRepository.findByMobile(request.getMobile())
	            .orElseThrow();

	    String token = jwtUtil.generateToken(user.getMobile(), user.getRole().name());

	    return ResponseEntity.ok(
	    	    new JwtResponse(token, user.getRole().name())
	    	);
	}

}
