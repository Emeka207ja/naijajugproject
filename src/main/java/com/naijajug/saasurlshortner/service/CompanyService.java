package com.naijajug.saasurlshortner.service;

import com.naijajug.saasurlshortner.dto.request.CreateCompanyRequest;
import com.naijajug.saasurlshortner.dto.response.CompanyProfile;
import com.naijajug.saasurlshortner.dto.response.CreateCompanyResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;

import java.util.UUID;

public interface CompanyService {
    ResponseWrapper<CreateCompanyResponse> createCompany(CreateCompanyRequest payload);

    ResponseWrapper<CompanyProfile> fetchCompanyProfile(UUID adminId);
    ResponseWrapper<CompanyProfile> fetchCompanyById(UUID companyId);
}
