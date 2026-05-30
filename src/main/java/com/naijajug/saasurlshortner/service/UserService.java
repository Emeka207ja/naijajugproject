package com.naijajug.saasurlshortner.service;

import com.naijajug.saasurlshortner.dto.request.CreateUserRequest;
import com.naijajug.saasurlshortner.dto.request.LoginRequest;
import com.naijajug.saasurlshortner.dto.response.AuthResponse;
import com.naijajug.saasurlshortner.dto.response.LogoutResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;

public interface UserService {
    ResponseWrapper<AuthResponse> signupAgent(CreateUserRequest payload);
    ResponseWrapper<AuthResponse> signupSystemAmin(CreateUserRequest payload);
    ResponseWrapper<AuthResponse> signupCustomer(CreateUserRequest payload);
    ResponseWrapper<AuthResponse> login(LoginRequest payload);
    ResponseWrapper<LogoutResponse> logOut();
}
