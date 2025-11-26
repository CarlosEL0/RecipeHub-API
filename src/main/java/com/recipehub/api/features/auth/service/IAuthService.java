package com.recipehub.api.features.auth.service;

import com.recipehub.api.features.auth.dto.AuthResponse;
import com.recipehub.api.features.auth.dto.LoginRequest;

public interface IAuthService {
    AuthResponse login(LoginRequest request);
}