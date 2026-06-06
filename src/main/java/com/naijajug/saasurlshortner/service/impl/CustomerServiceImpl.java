package com.naijajug.saasurlshortner.service.impl;

import com.naijajug.saasurlshortner.dto.proxy.CustomerProxy;
import com.naijajug.saasurlshortner.dto.proxy.UserProxy;
import com.naijajug.saasurlshortner.dto.request.CreateCustomerRequest;
import com.naijajug.saasurlshortner.dto.response.AuthResponse;
import com.naijajug.saasurlshortner.dto.response.CompanyProfile;
import com.naijajug.saasurlshortner.dto.response.CustomerProfile;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.exceptions.BadRequestException;
import com.naijajug.saasurlshortner.exceptions.ResourceNotFoundException;
import com.naijajug.saasurlshortner.model.CustomerModel;
import com.naijajug.saasurlshortner.repository.CustomerRepository;
import com.naijajug.saasurlshortner.service.CompanyService;
import com.naijajug.saasurlshortner.service.CustomerService;
import com.naijajug.saasurlshortner.service.UserService;
import com.naijajug.saasurlshortner.utils.SecurityUtilsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private  final CustomerRepository customerRepository;
    private final UserService userService;
    private  final CompanyService companyService;
    private final SecurityUtilsService securityUtilsService;
    @Override
    public ResponseWrapper<CustomerProfile> getCustomerProfileByUserId(UUID userId) {
        Optional<CustomerProxy> customerProxyOptional = customerRepository.findCustomerByUserId(userId);
        if (customerProxyOptional.isEmpty()) throw new ResourceNotFoundException("Customer not found!");
        CustomerProxy customerProxy = customerProxyOptional.get();
        CustomerProfile customerProfile = new CustomerProfile(customerProxy.getId(),
                customerProxy.getName(),
                customerProxy.getEmail(),
                customerProxy.getUserId(),
                customerProxy.getCompanyId(),
                customerProxy.getCreatedDate(),
                customerProxy.getUpdatedDate(),customerProxy.getCompanyName(),customerProxy.getAdminId());


        return ResponseWrapper.<CustomerProfile>builder()
                .data(customerProfile)
                .message("Customer profile fetched successfully!")
                .statusCode(HttpStatus.OK)
                .build();
    }

    @Override
    public ResponseWrapper<CustomerProfile> fetchCustomerProfile() {
       try {
           UserProxy loggedInUser = securityUtilsService.getSecurityPrincipal();
           securityUtilsService.validateCustomerInRole();
           return getCustomerProfileByUserId(loggedInUser.getId());
       }catch (Exception e){
           log.error("Error occurred: ",e);
           throw new BadRequestException(e.getMessage());
       }
    }


    @Override
    @Transactional
    public ResponseWrapper<AuthResponse> createCustomer(CreateCustomerRequest payload) {
        ResponseWrapper<CompanyProfile> companyProfileResponse = companyService.fetchCompanyById(payload.getCompanyId());
        CompanyProfile companyProfile = companyProfileResponse.getData();
        if (companyProfile == null) throw new ResourceNotFoundException("Error occurred: company not found!");

        ResponseWrapper<AuthResponse> authResponseResponse = userService.signupCustomer(payload);
        AuthResponse authResponse = authResponseResponse.getData();
        CustomerModel customer = CustomerModel.builder()
                .companyId(payload.getCompanyId())
                .userId(authResponse.getUserId())
                .name(payload.getName())
                .email(payload.getEmail())
                .build();

        customerRepository.save(customer);

        return authResponseResponse;
    }
}
