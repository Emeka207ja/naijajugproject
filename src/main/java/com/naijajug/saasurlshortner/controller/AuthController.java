package com.naijajug.saasurlshortner.controller;

import com.naijajug.saasurlshortner.dto.request.CreateCustomerRequest;
import com.naijajug.saasurlshortner.dto.request.CreateUserRequest;
import com.naijajug.saasurlshortner.dto.request.LoginRequest;
import com.naijajug.saasurlshortner.dto.response.AuthResponse;
import com.naijajug.saasurlshortner.dto.response.LogoutResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.service.CustomerService;
import com.naijajug.saasurlshortner.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final CustomerService customerService;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @PostMapping("/sysadmin/signup")
    public ResponseWrapper<AuthResponse> signupSystemAdmin(@RequestBody @Valid CreateUserRequest payload) {
        return userService.signupSystemAmin(payload);
    }

    @PostMapping("/agent/signup")
    public ResponseWrapper<AuthResponse> signupAgent(@RequestBody @Valid CreateUserRequest payload) {
        return userService.signupAgent(payload);
    }
    @PostMapping("/customer/signup")
    public ResponseWrapper<AuthResponse> signupCustomer(@RequestBody @Valid CreateCustomerRequest payload) {
        return customerService.createCustomer(payload);
    }

    @PostMapping("/login")
    public  ResponseWrapper<AuthResponse> login(@RequestBody @Valid LoginRequest payload) {
       return  userService.login(payload);
    }

    @PostMapping("/customer/login")
    public  ResponseWrapper<AuthResponse> customerLogin(@RequestBody @Valid LoginRequest payload,
                                                        @RequestHeader("X-COMPANY_ID")UUID companyId) {
        return  userService.customerLogin(payload,companyId);
    }

    @PutMapping("/logout")
    public  ResponseWrapper<LogoutResponse> logout() {
        return  userService.logOut();
    }
}
