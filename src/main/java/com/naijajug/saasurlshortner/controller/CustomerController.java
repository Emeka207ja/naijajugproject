package com.naijajug.saasurlshortner.controller;

import com.naijajug.saasurlshortner.dto.response.CustomerProfile;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {
    private  final CustomerService customerService;

    @GetMapping("/profile")
    @PreAuthorize("hasRole('USER')")
    ResponseWrapper<CustomerProfile> fetchCustomerProfile(){
        return customerService.fetchCustomerProfile();
    }
}
