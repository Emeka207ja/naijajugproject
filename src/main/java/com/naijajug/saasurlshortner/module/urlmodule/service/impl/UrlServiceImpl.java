package com.naijajug.saasurlshortner.module.urlmodule.service.impl;

import com.naijajug.saasurlshortner.dto.proxy.CustomerProxy;
import com.naijajug.saasurlshortner.dto.request.UrlDto;
import com.naijajug.saasurlshortner.dto.response.CompanyProfile;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.dto.response.ServiceOfferingResponse;
import com.naijajug.saasurlshortner.dto.response.UrlResponse;
import com.naijajug.saasurlshortner.enums.ServiceOffering;
import com.naijajug.saasurlshortner.exceptions.AccessDeniedException;
import com.naijajug.saasurlshortner.exceptions.ResourceNotFoundException;
import com.naijajug.saasurlshortner.model.UrlShortenerModel;
import com.naijajug.saasurlshortner.module.urlmodule.repository.UrlShortenerRepository;
import com.naijajug.saasurlshortner.module.urlmodule.service.UrlService;
import com.naijajug.saasurlshortner.service.CompanyService;
import com.naijajug.saasurlshortner.utils.SecurityUtilsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {
    private final CompanyService companyService;
    private  final SecurityUtilsService securityUtilsService;
    private final UrlShortenerRepository urlShortenerRepository;
    @Override
    public ResponseWrapper<UrlResponse> generateShortUrl(UrlDto payload) {
        CustomerProxy loggedInCustomer  = securityUtilsService.getAuthenticatedCustomer();
        CompanyProfile companyProfile = validateCompanyModules(loggedInCustomer.getCompanyId());

        String shortCode;
      do {
          shortCode = generateRandomCode(8);
      }while (urlShortenerRepository.existsByShortCode(shortCode));

        UrlShortenerModel shortenerModel = UrlShortenerModel.builder()
                .longUrl(payload.getUrl())
                .shortCode(shortCode)
                .companyId(loggedInCustomer.getCompanyId())
                .customerId(loggedInCustomer.getId())
                .build();
        urlShortenerRepository.save(shortenerModel);
        String companyBaseUrl  = companyProfile.getBaseUrl();
        String updatedUrl = companyBaseUrl + shortCode;
        UrlResponse response = new UrlResponse(updatedUrl);
        return ResponseWrapper.<UrlResponse>builder()
                .data(response)
                .message("url shortened successfully")
                .statusCode(HttpStatus.CREATED)
                .build();
    }

    private CompanyProfile validateCompanyModules(UUID companyId) {
        ResponseWrapper<CompanyProfile> companyProfileResponseWrapper = companyService.fetchCompanyProfile(companyId);
        CompanyProfile companyProfile = companyProfileResponseWrapper.getData();
        if (companyProfile == null) throw  new ResourceNotFoundException("Company profile not found!");

        List<ServiceOfferingResponse> modules = companyProfile.getModules();
        Set<ServiceOffering> serviceOfferings = new HashSet<>();
        for (ServiceOfferingResponse response : modules){
            serviceOfferings.add(response.getService());
        }

        if (!serviceOfferings.contains(ServiceOffering.URL_SHORTNER_SERVICE)) throw new AccessDeniedException("Unauthorized activity");
        return companyProfile;
    }

    @Override
    public ResponseWrapper<UrlResponse> redirectToLongUrl(String shortCode) {
        Optional<UrlShortenerModel> urlShortenerModelOptional = urlShortenerRepository.findByShortCode(shortCode);
        if (urlShortenerModelOptional.isEmpty()) throw new ResourceNotFoundException("Url resource not found!");
        UrlShortenerModel shortenerModel = urlShortenerModelOptional.get();
        validateCompanyModules(shortenerModel.getCompanyId());

        UrlResponse response = new UrlResponse(shortenerModel.getLongUrl());
        return ResponseWrapper.<UrlResponse>builder()
                .data(response)
                .message("url shortened successfully")
                .statusCode(HttpStatus.CREATED)
                .build();
    }




    private static  String generateRandomCode(int length){
        String base62String = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(); //""
        for (int i = 0; i < length; i++){
            sb.append(
                    base62String.charAt(
                            random.nextInt(
                                    base62String.length()
                            )
                    )
            );
        }
        return  sb.toString();
    }
}
