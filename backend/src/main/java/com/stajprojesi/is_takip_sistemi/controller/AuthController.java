package com.stajprojesi.is_takip_sistemi.controller;

import com.stajprojesi.is_takip_sistemi.dto.RegisterRequest;
import com.stajprojesi.is_takip_sistemi.entity.Employee;
import com.stajprojesi.is_takip_sistemi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.stajprojesi.is_takip_sistemi.dto.LoginRequest;
import com.stajprojesi.is_takip_sistemi.dto.LoginResponse;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Employee> register(@RequestBody RegisterRequest request) {
        Employee savedEmployee = authService.register(request);
        return ResponseEntity.ok(savedEmployee);
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}