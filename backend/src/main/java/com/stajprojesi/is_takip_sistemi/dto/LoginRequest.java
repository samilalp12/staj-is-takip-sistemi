package com.stajprojesi.is_takip_sistemi.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}