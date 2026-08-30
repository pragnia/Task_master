package com.taskmanager.service;

import com.taskmanager.dto.request.*;
import com.taskmanager.dto.response.AuthResponse;
import com.taskmanager.dto.response.UserResponse;
import com.taskmanager.entity.User;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);

    void logout(String email);

    void changePassword(String email, ChangePasswordRequest request);

    UserResponse getCurrentUser(String email);

    UserResponse updateProfile(String email, UpdateUserRequest request);
}
