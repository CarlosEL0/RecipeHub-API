package com.recipehub.api.features.auth.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private Long id;
    private String name;
    private String email;
    private String token;
}