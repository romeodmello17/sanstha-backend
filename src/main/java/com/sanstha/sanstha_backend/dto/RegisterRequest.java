package com.sanstha.sanstha_backend.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z ]{2,50}$")
    private String firstName;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z ]{2,50}$")
    private String lastName;

    @NotBlank
    @Size(min = 10)
    private String fullAddress;

    @NotBlank
    private String villageAddress;

    @NotBlank
    private String city;

    @Pattern(regexp = "^[0-9]{12}$")
    private String aadharNumber;

    @Pattern(regexp = "^[6-9][0-9]{9}$")
    private String mobile;

    @Min(10)
    @Max(100)
    private Integer age;

    // Malkari only true/false
    private Boolean isMalkariDevotee;

    // Spiritual Initiation
    private Boolean spiritualInitiation;
    private LocalDate initiationDate;
    private String initiationPlace;

    // Multiple checkbox
    private List<String> wariParticipation;

    @Pattern(regexp = "MAIN|SECONDARY")
    private String devoteeType;
}

