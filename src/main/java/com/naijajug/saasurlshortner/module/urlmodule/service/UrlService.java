package com.naijajug.saasurlshortner.module.urlmodule.service;

import com.naijajug.saasurlshortner.dto.request.UrlDto;
import com.naijajug.saasurlshortner.dto.response.ResponseWrapper;
import com.naijajug.saasurlshortner.dto.response.UrlResponse;

public interface UrlService {

    ResponseWrapper<UrlResponse> generateShortUrl(UrlDto payload);
    ResponseWrapper<UrlResponse> redirectToLongUrl(String shortCode);
}
