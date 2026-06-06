package com.naijajug.saasurlshortner.controller;

import com.naijajug.saasurlshortner.dto.request.CreateCompanyRequest;
import com.naijajug.saasurlshortner.dto.response.CompanyProfile;
import com.naijajug.saasurlshortner.dto.response.CreateCompanyResponse;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;
    @PostMapping("/create-company")
    public  ResponseWrapper<CreateCompanyResponse> createCompany(@RequestBody @Valid CreateCompanyRequest payload){
        return companyService.createCompany(payload);
    }

    @GetMapping("/company-profile")
    public  ResponseWrapper<CompanyProfile> getCompanyProfile(@RequestParam(name = "adminId",required = false)UUID adminId){
        return companyService.fetchCompanyProfileByAdminId(adminId);
    }

    @GetMapping("/company-profile/{id}")
    public  ResponseWrapper<CompanyProfile> getCompanyProfileById(@PathVariable("id") UUID id){
        return companyService.fetchCompanyProfile(id);
    }
}
