package com.naijajug.saasurlshortner.service.impl;

import com.naijajug.saasurlshortner.dto.response.CustomerProfile;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {
    @Override
    public ResponseWrapper<CustomerProfile> getCustomerProfileByUserId(UUID userId) {
        return null;
    }
}
