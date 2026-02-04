package com.drive.service;

import com.drive.dto.AuthResponse;
import com.drive.dto.LoginRequest;
import com.drive.dto.RegisterRequest;

public interface AuthService {

    void register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
