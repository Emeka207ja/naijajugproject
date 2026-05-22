package com.naijajug.saasurlshortner.service;

import com.naijajug.saasurlshortner.dto.request.CreateProductOffering;
import com.naijajug.saasurlshortner.dto.response.CreateProductResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.dto.response.ServiceOfferingResponse;

import java.util.List;
import java.util.UUID;

public interface ProductOfferingService {
    ResponseWrapper<CreateProductResponse> createService(CreateProductOffering payload);
    ResponseWrapper<CreateProductResponse> disableService(UUID serviceId);
    ResponseWrapper<CreateProductResponse> enableService(UUID serviceId);
    ResponseWrapper<List<ServiceOfferingResponse>> fetchImplementedService();


}
