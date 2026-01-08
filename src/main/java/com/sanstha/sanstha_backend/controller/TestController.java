package com.sanstha.sanstha_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/user/test")
    public String userTest() {
        return "User authenticated successfully";
    }

    @GetMapping("/admin/test")
    public String adminTest() {
        return "Admin authenticated successfully";
    }
}

