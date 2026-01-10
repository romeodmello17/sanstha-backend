package com.sanstha.sanstha_backend.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(length = 500)
    private String fullAddress;

    private String villageAddress;
    private String city;

    private String aadharNumber;
    private String mobile;
    private Integer age;

    // Malkari (Only true/false)
    private Boolean isMalkariDevotee;

    // Spiritual Initiation
    private Boolean spiritualInitiation;
    private LocalDate initiationDate;
    private String initiationPlace;

    // Multiple Wari (comma separated)
    private String wariParticipation;

    // MAIN / SECONDARY
    private String devoteeType;

    private Boolean active;
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Role role;
}







