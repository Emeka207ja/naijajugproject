package com.naijajug.saasurlshortner.service.impl;

import com.naijajug.saasurlshortner.dto.proxy.PrincipalServiceProxy;
import com.naijajug.saasurlshortner.dto.proxy.UserProxy;
import com.naijajug.saasurlshortner.dto.request.CreateProductOffering;
import com.naijajug.saasurlshortner.dto.response.CreateProductResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.dto.response.ServiceOfferingResponse;
import com.naijajug.saasurlshortner.enums.ServiceOffering;
import com.naijajug.saasurlshortner.enums.UserType;
import com.naijajug.saasurlshortner.exceptions.AccessDeniedException;
import com.naijajug.saasurlshortner.repository.AgentServiceOfferingRepository;
import com.naijajug.saasurlshortner.repository.PrincipalServiceOfferingRepository;
import com.naijajug.saasurlshortner.service.ProductOfferingService;
import com.naijajug.saasurlshortner.utils.SecurityUtilsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductOfferingServiceImpl implements ProductOfferingService {
    private final PrincipalServiceOfferingRepository principalServiceOfferingRepository;
    private  final AgentServiceOfferingRepository agentServiceOfferingRepository;
    private  final SecurityUtilsService securityUtilsService;


    @Override
    public ResponseWrapper<CreateProductResponse> createService(CreateProductOffering payload) {

        UserProxy loggedInUser = getSecurityPrincipal();

        return null;
    }

    @Override
    public ResponseWrapper<CreateProductResponse> disableService(UUID serviceId) {
        return null;
    }

    @Override
    public ResponseWrapper<CreateProductResponse> enableService(UUID serviceId) {
        return null;
    }

    @Override
    public ResponseWrapper<List<ServiceOfferingResponse>> fetchImplementedService() {
        UserProxy loggedInUser = getSecurityPrincipal();
        if (loggedInUser.getUserType().equals(UserType.SYSTEM_ADMIN)){
            Set<ServiceOffering> serviceOfferings = ServiceOffering.listImplementedServices();
            List<ServiceOfferingResponse> services = serviceOfferings.stream().map(item -> new ServiceOfferingResponse(item,item.getDescription(),null)).toList();
            return ResponseWrapper.<List<ServiceOfferingResponse>>builder()
                    .data(services)
                    .message("Service fetched successfully")
                    .statusCode(HttpStatus.OK)
                    .build();
        }
        List<PrincipalServiceProxy> serviceProxies = principalServiceOfferingRepository.fetchImplementedProducts();
        List<ServiceOfferingResponse> services =  serviceProxies.stream().map(item ->new ServiceOfferingResponse(item.getService(),item.getService().getDescription(),item.getId())).toList();

        return ResponseWrapper.<List<ServiceOfferingResponse>>builder()
                .data(services)
                .message("Service fetched successfully")
                .statusCode(HttpStatus.OK)
                .build();
    }



    private UserProxy getSecurityPrincipal(){
        Optional<UserProxy> userProxyOptional = securityUtilsService.getPrincipal();
        if (userProxyOptional.isEmpty()) throw new AccessDeniedException("Error occurred!");
        return userProxyOptional.get();
    }
}
