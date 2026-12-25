package com.somnath.taskflow.service;

import com.somnath.taskflow.dto.AuthResponse;
import com.somnath.taskflow.dto.LoginRequest;
import com.somnath.taskflow.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}