package com.naijajug.saasurlshortner.service;

import com.naijajug.saasurlshortner.dto.response.CustomerProfile;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;

import java.util.UUID;

public interface CustomerService {
    ResponseWrapper<CustomerProfile> getCustomerProfileByUserId(UUID userId);
}
