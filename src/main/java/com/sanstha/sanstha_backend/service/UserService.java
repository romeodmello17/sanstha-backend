package com.sanstha.sanstha_backend.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.sanstha.sanstha_backend.dto.OtpRequest;
import com.sanstha.sanstha_backend.dto.OtpVerifyRequest;
import com.sanstha.sanstha_backend.dto.RegisterRequest;
import com.sanstha.sanstha_backend.dto.JwtResponse;
import com.sanstha.sanstha_backend.entity.OtpCode;
import com.sanstha.sanstha_backend.entity.Role;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.repository.OtpRepository;
import com.sanstha.sanstha_backend.repository.UserRepository;
import com.sanstha.sanstha_backend.util.JwtUtil;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final JwtUtil jwtUtil;

    // REGISTER USER
    public String register(RegisterRequest request) {

        if (userRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile already exists");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .mobile(request.getMobile())
                .city(request.getCity())
                .age(request.getAge())
                .role(Role.USER)
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return "Registration successful";
    }

    @Transactional
    public String sendOtp(OtpRequest request) {

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        OtpCode otpCode = OtpCode.builder()
                .mobile(request.getMobile())
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(otpCode);

        // TEMP: print OTP in console for testing
        System.out.println("OTP: " + otp);

        return "OTP sent successfully";
    }

    // VERIFY OTP + LOGIN
    public JwtResponse verifyOtp(OtpVerifyRequest request) {

        OtpCode otpCode = otpRepository.findByMobile(request.getMobile())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (otpCode.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!otpCode.getOtp().equals(request.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        User user = userRepository.findByMobile(request.getMobile())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getMobile(), user.getRole().name());

        return new JwtResponse(token, user.getRole().name());
    }
}
