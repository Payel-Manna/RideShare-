package com.payel.uber.service;

import com.payel.uber.dto.auth.AuthResponse;
import com.payel.uber.dto.auth.LoginRequest;
import com.payel.uber.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
