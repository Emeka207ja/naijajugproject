package com.naijajug.saasurlshortner.service;

import com.naijajug.saasurlshortner.dto.request.CreateAgentProductOfferingRequest;
import com.naijajug.saasurlshortner.dto.request.CreatePrincipalProductOfferingRequest;
import com.naijajug.saasurlshortner.dto.response.CreateProductResponse;
import com.naijajug.saasurlshortner.dto.response.EnableServiceRequests;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.dto.response.ServiceOfferingResponse;

import java.util.List;
import java.util.UUID;

public interface ProductOfferingService {
    ResponseWrapper<CreateProductResponse> createPrincipalService(CreatePrincipalProductOfferingRequest payload);
    ResponseWrapper<CreateProductResponse> createAgentService(CreateAgentProductOfferingRequest payload);
    ResponseWrapper<CreateProductResponse> disableAgentService(UUID serviceId);
    ResponseWrapper<CreateProductResponse> disablePrincipalService(UUID serviceId);
    ResponseWrapper<CreateProductResponse> enablePrincipalService(UUID serviceId);
    ResponseWrapper<CreateProductResponse> enableAgentService(UUID serviceId);
    ResponseWrapper<CreateProductResponse> createServiceEnableRequest(UUID serviceId);
    ResponseWrapper<List<ServiceOfferingResponse>> fetchImplementedService();
    ResponseWrapper<List<ServiceOfferingResponse>> fetchAgentService(UUID adminId);
    ResponseWrapper<List<EnableServiceRequests>> fetchAgentEnableServiceRequests();


}
